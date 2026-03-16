package com.visa.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.visa.common.BusinessException;
import com.visa.common.Result;
import com.visa.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

/**
 * JWT拦截器
 * 用于验证请求中的JWT Token
 * 
 * @author System
 * @since 2026-03-16
 */
@Slf4j
@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 处理OPTIONS请求
        if ("OPTIONS".equals(request.getMethod())) {
            return true;
        }

        // 获取请求头中的Token
        String token = request.getHeader("Authorization");
        
        if (token == null || token.isEmpty()) {
            log.warn("请求未携带Token，URI: {}", request.getRequestURI());
            returnJson(response, Result.error(401, "未登录或登录已过期"));
            return false;
        }

        // 去除Bearer前缀
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        // 验证Token
        if (!jwtUtil.validateToken(token)) {
            log.warn("Token无效或已过期，URI: {}", request.getRequestURI());
            returnJson(response, Result.error(401, "登录已过期，请重新登录"));
            return false;
        }

        // 将用户信息存入请求属性中，供Controller使用
        try {
            Long userId = jwtUtil.getUserIdFromToken(token);
            String username = jwtUtil.getUsernameFromToken(token);
            String role = jwtUtil.getRoleFromToken(token);
            
            request.setAttribute("userId", userId);
            request.setAttribute("username", username);
            request.setAttribute("role", role);
            
            log.debug("Token验证成功，用户ID: {}, 用户名: {}, 角色: {}", userId, username, role);
        } catch (Exception e) {
            log.error("解析Token失败", e);
            returnJson(response, Result.error(401, "Token解析失败"));
            return false;
        }

        return true;
    }

    /**
     * 返回JSON格式的响应
     */
    private void returnJson(HttpServletResponse response, Result<?> result) {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=utf-8");
        try (PrintWriter writer = response.getWriter()) {
            writer.print(new ObjectMapper().writeValueAsString(result));
            writer.flush();
        } catch (Exception e) {
            log.error("返回JSON响应失败", e);
        }
    }
}
