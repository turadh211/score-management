package com.example.score.config;

import com.example.score.common.BizException;
import com.example.score.entity.User;
import com.example.score.mapper.UserMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final TokenManager tokenManager;
    private final UserMapper userMapper;

    public AuthInterceptor(TokenManager tokenManager, UserMapper userMapper) {
        this.tokenManager = tokenManager;
        this.userMapper = userMapper;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        String token = request.getHeader("Authorization");
        Long userId = tokenManager.getUserId(token);
        if (userId == null) {
            throw new BizException(401, "未登录或登录已过期");
        }
        User user = userMapper.selectById(userId);
        if (user == null || user.getStatus() == null || user.getStatus() == 0) {
            throw new BizException(401, "账号不存在或已停用");
        }
        request.setAttribute("userId", user.getUserId());
        request.setAttribute("role", user.getRole());

        String uri = request.getRequestURI();
        String role = user.getRole();
        if (uri.startsWith("/api/admin") && !"admin".equals(role)) {
            throw new BizException(403, "无权限访问");
        }
        if (uri.startsWith("/api/teacher") && !"teacher".equals(role)) {
            throw new BizException(403, "无权限访问");
        }
        if (uri.startsWith("/api/student") && !"student".equals(role)) {
            throw new BizException(403, "无权限访问");
        }
        return true;
    }
}