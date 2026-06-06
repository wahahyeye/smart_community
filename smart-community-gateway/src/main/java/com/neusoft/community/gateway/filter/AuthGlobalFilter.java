package com.neusoft.community.gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/**
 * 全局认证过滤器
 * - 白名单路径直接放行
 * - 其他路径校验 Token
 * - 校验通过后向 Header 注入用户信息传递给下游服务
 */
@Slf4j
@Component
public class AuthGlobalFilter implements GlobalFilter, Ordered {

    @Value("${jwt.secret}")
    private String secret;

    private final StringRedisTemplate redisTemplate;
    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    private static final String USER_PREFIX = "auth:user:token:";
    private static final String ADMIN_PREFIX = "auth:admin:token:";
    private static final String MERCHANT_PREFIX = "auth:merchant:token:";

    /**
     * 白名单路径（无需认证）
     */
    private static final List<String> WHITE_LIST = List.of(
            "/api/auth/user/login",
            "/api/auth/user/register",
            "/api/auth/admin/login",
            "/api/auth/merchant/login",
            "/api/auth/merchant/register",
            "/api/auth/merchant/list",
            "/api/mall/product/list",
            "/api/mall/product/detail/**",
            "/api/mall/category/list",
            "/api/community/notice/list",
            "/api/community/park/list",
            "/api/community/park/available",
            "/api/community/fee/config",
            "/api/user/wallet/deduct",
            "/api/file/render/**",
            "/api/file/download/**",
            "/doc.html",
            "/swagger-ui/**",
            "/webjars/**",
            "/v3/api-docs/**"
    );

    public AuthGlobalFilter(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();

        // 白名单放行
        if (isWhitePath(path)) {
            return chain.filter(exchange);
        }

        // 提取 Token
        String token = extractToken(exchange.getRequest());
        if (token == null || token.isEmpty()) {
            return unauthorized(exchange, "缺少令牌，请重新登录");
        }

        // 校验 Token 并获取用户信息
        TokenInfo tokenInfo = validateAndGetInfo(token);
        if (tokenInfo == null) {
            return unauthorized(exchange, "令牌无效或已过期");
        }

        // multipart 请求不做 request mutation（避免丢失请求体），直接透传
        String contentType = exchange.getRequest().getHeaders().getFirst(HttpHeaders.CONTENT_TYPE);
        if (contentType != null && contentType.contains("multipart/form-data")) {
            return chain.filter(exchange);
        }

        // 向请求头注入用户信息，传递给下游微服务
        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                .header("X-User-Id", String.valueOf(tokenInfo.userId))
                .header("X-User-Role", tokenInfo.role)
                .header("X-User-Token", token)
                .build();

        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }

    @Override
    public int getOrder() {
        return -100;
    }

    // ============ 辅助方法 ============

    private boolean isWhitePath(String path) {
        return WHITE_LIST.stream().anyMatch(pattern -> pathMatcher.match(pattern, path));
    }

    private String extractToken(ServerHttpRequest request) {
        String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        return authHeader;
    }

    private TokenInfo validateAndGetInfo(String token) {
        // 1. 尝试从 Redis 获取
        String val = redisTemplate.opsForValue().get(USER_PREFIX + token);
        if (val != null) return new TokenInfo(Long.parseLong(val), "USER");

        val = redisTemplate.opsForValue().get(ADMIN_PREFIX + token);
        if (val != null) return new TokenInfo(Long.parseLong(val), "ADMIN");

        val = redisTemplate.opsForValue().get(MERCHANT_PREFIX + token);
        if (val != null) return new TokenInfo(Long.parseLong(val), "MERCHANT");

        // 2. 尝试 JWT 解析
        try {
            byte[] keyBytes;
            try {
                keyBytes = Decoders.BASE64.decode(secret);
            } catch (Exception e) {
                keyBytes = secret.getBytes(StandardCharsets.UTF_8);
            }
            if (keyBytes.length < 32) {
                keyBytes = Arrays.copyOf(keyBytes, 32);
            }
            SecretKey key = Keys.hmacShaKeyFor(keyBytes);
            Claims claims = Jwts.parser().verifyWith(key).build()
                    .parseSignedClaims(token).getPayload();
            Object userIdObj = claims.get("userId");
            Long userId = null;
            if (userIdObj instanceof Number) {
                userId = ((Number) userIdObj).longValue();
            }
            String role = (String) claims.get("role");
            if (userId != null && role != null) {
                return new TokenInfo(userId, role);
            }
        } catch (Exception ignored) {}

        return null;
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange, String message) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        String body = "{\"code\":401,\"message\":\"" + message + "\"}";
        DataBuffer buffer = response.bufferFactory().wrap(body.getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }

    record TokenInfo(Long userId, String role) {}
}
