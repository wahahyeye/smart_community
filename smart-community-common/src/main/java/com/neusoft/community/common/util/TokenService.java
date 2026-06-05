package com.neusoft.community.common.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

/**
 * 基于 Redis 的 Token 服务（支持 user / admin / merchant）
 */
@Service
public class TokenService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Value("${jwt.expiration}")
    private Long expirationMillis;

    private static final String USER_PREFIX = "auth:user:token:";
    private static final String ADMIN_PREFIX = "auth:admin:token:";
    private static final String MERCHANT_PREFIX = "auth:merchant:token:";

    public String generateTokenForUser(Long userId) {
        return generateToken(USER_PREFIX, userId);
    }

    public String generateTokenForAdmin(Long adminId) {
        return generateToken(ADMIN_PREFIX, adminId);
    }

    public String generateTokenForMerchant(Long merchantId) {
        return generateToken(MERCHANT_PREFIX, merchantId);
    }

    private String generateToken(String prefix, Long id) {
        String token = UUID.randomUUID().toString().replace("-", "");
        String key = prefix + token;
        redisTemplate.opsForValue().set(key, String.valueOf(id), Duration.ofMillis(expirationMillis));
        return token;
    }

    public boolean validateToken(String token) {
        return getUserIdFromToken(token) != null;
    }

    /**
     * 根据 token 获取对应的 ID（用户/管理员/商家通用）
     */
    public Long getUserIdFromToken(String token) {
        if (token == null || token.isEmpty()) return null;
        String val = redisTemplate.opsForValue().get(USER_PREFIX + token);
        if (val != null) return Long.parseLong(val);
        val = redisTemplate.opsForValue().get(ADMIN_PREFIX + token);
        if (val != null) return Long.parseLong(val);
        val = redisTemplate.opsForValue().get(MERCHANT_PREFIX + token);
        if (val != null) return Long.parseLong(val);
        return null;
    }

    /**
     * 获取指定类型的 token 对应 ID
     */
    public Long getUserTokenId(String token) {
        if (token == null || token.isEmpty()) return null;
        String val = redisTemplate.opsForValue().get(USER_PREFIX + token);
        return val != null ? Long.parseLong(val) : null;
    }

    public Long getAdminTokenId(String token) {
        if (token == null || token.isEmpty()) return null;
        String val = redisTemplate.opsForValue().get(ADMIN_PREFIX + token);
        return val != null ? Long.parseLong(val) : null;
    }

    public Long getMerchantTokenId(String token) {
        if (token == null || token.isEmpty()) return null;
        String val = redisTemplate.opsForValue().get(MERCHANT_PREFIX + token);
        return val != null ? Long.parseLong(val) : null;
    }

    /**
     * 删除 token（退出登录）
     */
    public void invalidateToken(String token) {
        if (token == null || token.isEmpty()) return;
        redisTemplate.delete(USER_PREFIX + token);
        redisTemplate.delete(ADMIN_PREFIX + token);
        redisTemplate.delete(MERCHANT_PREFIX + token);
    }
}
