package com.mwt.oes.config;

import com.mwt.oes.util.JwtUtil;
import com.mwt.oes.util.ServerResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * JWT认证拦截器
 * 用于验证请求中的JWT令牌
 */
@Component
public class JwtAuthenticationInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 处理跨域预检请求
        if ("OPTIONS".equals(request.getMethod())) {
            return true;
        }

        // 获取Authorization头
        String authHeader = request.getHeader("Authorization");
        
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            sendErrorResponse(response, "缺少认证令牌");
            return false;
        }

        // 提取令牌
        String token = authHeader.substring(7);
        
        try {
            // 验证令牌
            if (!jwtUtil.validateToken(token)) {
                sendErrorResponse(response, "令牌无效或已过期");
                return false;
            }

            // 将用户信息存储到请求属性中，供后续使用
            String userId = jwtUtil.getUserIdFromToken(token);
            String userType = jwtUtil.getUserTypeFromToken(token);
            String username = jwtUtil.getUsernameFromToken(token);
            
            request.setAttribute("userId", userId);
            request.setAttribute("userType", userType);
            request.setAttribute("username", username);
            
            return true;
            
        } catch (Exception e) {
            sendErrorResponse(response, "令牌解析失败");
            return false;
        }
    }

    /**
     * 发送错误响应
     * @param response HTTP响应
     * @param message 错误消息
     * @throws IOException IO异常
     */
    private void sendErrorResponse(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        
        ServerResponse<Object> errorResponse = ServerResponse.createByError(message);
        ObjectMapper mapper = new ObjectMapper();
        String jsonResponse = mapper.writeValueAsString(errorResponse);
        
        PrintWriter writer = response.getWriter();
        writer.write(jsonResponse);
        writer.flush();
        writer.close();
    }
}
