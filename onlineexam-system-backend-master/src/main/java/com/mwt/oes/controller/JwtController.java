package com.mwt.oes.controller;

import com.mwt.oes.util.JwtUtil;
import com.mwt.oes.util.ServerResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * JWT令牌管理控制器
 * 提供令牌刷新等功能
 */
@CrossOrigin
@RestController
@RequestMapping("/api/auth")
public class JwtController {

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * 刷新JWT令牌
     * @param token 当前令牌
     * @return 新的令牌
     */
    @RequestMapping(value = "/refresh", method = RequestMethod.POST)
    public ServerResponse refreshToken(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        
        if (token == null || token.isEmpty()) {
            return ServerResponse.createByError("令牌不能为空");
        }

        try {
            // 验证当前令牌
            if (!jwtUtil.validateToken(token)) {
                return ServerResponse.createByError("令牌无效或已过期");
            }

            // 获取用户信息
            String userId = jwtUtil.getUserIdFromToken(token);
            String userType = jwtUtil.getUserTypeFromToken(token);
            String username = jwtUtil.getUsernameFromToken(token);

            // 生成新令牌
            String newToken = jwtUtil.generateToken(userId, userType, username);

            // 返回新令牌
            Map<String, Object> responseData = new HashMap<>();
            responseData.put("token", newToken);
            responseData.put("userId", userId);
            responseData.put("userType", userType);
            responseData.put("username", username);

            return ServerResponse.createBySuccess("令牌刷新成功", responseData);

        } catch (Exception e) {
            return ServerResponse.createByError("令牌刷新失败");
        }
    }

    /**
     * 验证令牌有效性
     * @param token JWT令牌
     * @return 验证结果
     */
    @RequestMapping(value = "/validate", method = RequestMethod.POST)
    public ServerResponse validateToken(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        
        if (token == null || token.isEmpty()) {
            return ServerResponse.createByError("令牌不能为空");
        }

        try {
            boolean isValid = jwtUtil.validateToken(token);
            
            if (isValid) {
                String userId = jwtUtil.getUserIdFromToken(token);
                String userType = jwtUtil.getUserTypeFromToken(token);
                String username = jwtUtil.getUsernameFromToken(token);
                
                Map<String, Object> userInfo = new HashMap<>();
                userInfo.put("userId", userId);
                userInfo.put("userType", userType);
                userInfo.put("username", username);
                
                return ServerResponse.createBySuccess("令牌有效", userInfo);
            } else {
                return ServerResponse.createByError("令牌无效或已过期");
            }
        } catch (Exception e) {
            return ServerResponse.createByError("令牌验证失败");
        }
    }
}
