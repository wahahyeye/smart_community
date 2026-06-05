package com.neusoft.community.common.interceptor;

import com.neusoft.community.common.annotation.NoAuth;
import com.neusoft.community.common.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 通用认证拦截器 - 网关层已校验 token，此处仅提取用户信息
 * 在微服务架构中，网关负责认证，服务内部此拦截器提取 userId
 */
@Slf4j
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        if (handlerMethod.getMethodAnnotation(NoAuth.class) != null) {
            return true;
        }

        // 从网关传递的 Header 中获取用户信息
        String userIdHeader = request.getHeader("X-User-Id");
        String userRoleHeader = request.getHeader("X-User-Role");

        if (StringUtils.hasText(userIdHeader)) {
            request.setAttribute("userId", Long.parseLong(userIdHeader));
            request.setAttribute("userRole", userRoleHeader);
            return true;
        }

        // 兼容直接传递 JWT 的场景
        String token = request.getHeader("Authorization");
        if (StringUtils.hasText(token) && token.startsWith("Bearer ")) {
            token = token.substring(7);
            if (jwtUtil.validateToken(token)) {
                Long userId = jwtUtil.getUserIdFromJwt(token);
                String role = jwtUtil.getRoleFromJwt(token);
                request.setAttribute("userId", userId);
                request.setAttribute("userRole", role);
                return true;
            }
        }

        log.warn("未认证请求: {}", request.getRequestURI());
        response.setStatus(401);
        response.setContentType("application/json;charset=UTF-8");
        try {
            response.getWriter().write("{\"code\":401,\"message\":\"Unauthorized\"}");
        } catch (Exception ignored) {}
        return false;
    }
}
