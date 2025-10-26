package com.mwt.oes.service;

import com.mwt.oes.util.CaptchaUtil;
import com.mwt.oes.util.ServerResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 验证码服务类
 * 统一管理验证码的生成、验证和缓存
 */
@Service
public class CaptchaService {

    @Autowired
    private CaptchaUtil captchaUtil;

    // 验证码缓存，存储验证码ID和对应的验证码文本
    private static final Map<String, String> captchaCache = new ConcurrentHashMap<>();
    
    // 验证码过期时间（5分钟）
    private static final long CAPTCHA_EXPIRE_TIME = 5 * 60 * 1000;
    
    // 验证码ID和生成时间的映射
    private static final Map<String, Long> captchaTimeCache = new ConcurrentHashMap<>();

    /**
     * 生成验证码
     * @return 包含验证码ID和图片的Map
     */
    public Map<String, Object> generateCaptcha() {
        // 生成验证码
        CaptchaUtil.CaptchaResult captchaResult = captchaUtil.generateCaptcha();
        
        // 生成验证码ID
        String captchaId = UUID.randomUUID().toString();
        
        // 存储验证码到缓存
        captchaCache.put(captchaId, captchaResult.getCaptchaText());
        captchaTimeCache.put(captchaId, System.currentTimeMillis());
        
        // 清理过期的验证码
        cleanExpiredCaptchas();
        
        // 返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("captchaId", captchaId);
        result.put("captchaImage", captchaResult.getBase64Image());
        
        return result;
    }

    /**
     * 验证验证码
     * @param captchaId 验证码ID
     * @param captchaCode 用户输入的验证码
     * @return 验证结果
     */
    public ServerResponse verifyCaptcha(String captchaId, String captchaCode) {
        if (captchaId == null || captchaId.isEmpty()) {
            return ServerResponse.createByError("验证码ID不能为空");
        }
        
        if (captchaCode == null || captchaCode.isEmpty()) {
            return ServerResponse.createByError("验证码不能为空");
        }
        
        // 检查验证码是否存在
        String storedCaptcha = captchaCache.get(captchaId);
        if (storedCaptcha == null) {
            return ServerResponse.createByError("验证码已过期或不存在");
        }
        
        // 检查验证码是否过期
        Long generateTime = captchaTimeCache.get(captchaId);
        if (generateTime == null || System.currentTimeMillis() - generateTime > CAPTCHA_EXPIRE_TIME) {
            // 清理过期的验证码
            captchaCache.remove(captchaId);
            captchaTimeCache.remove(captchaId);
            return ServerResponse.createByError("验证码已过期");
        }
        
        // 验证验证码（不区分大小写）
        if (storedCaptcha.equalsIgnoreCase(captchaCode)) {
            // 验证成功后删除验证码
            captchaCache.remove(captchaId);
            captchaTimeCache.remove(captchaId);
            return ServerResponse.createBySuccess("验证码验证成功", null);
        } else {
            return ServerResponse.createByError("验证码错误");
        }
    }

    /**
     * 清理过期的验证码
     */
    private void cleanExpiredCaptchas() {
        long currentTime = System.currentTimeMillis();
        captchaTimeCache.entrySet().removeIf(entry -> {
            if (currentTime - entry.getValue() > CAPTCHA_EXPIRE_TIME) {
                captchaCache.remove(entry.getKey());
                return true;
            }
            return false;
        });
    }

    /**
     * 检查验证码是否存在且未过期
     * @param captchaId 验证码ID
     * @return 是否存在且未过期
     */
    public boolean isCaptchaValid(String captchaId) {
        if (captchaId == null || captchaId.isEmpty()) {
            return false;
        }
        
        String storedCaptcha = captchaCache.get(captchaId);
        if (storedCaptcha == null) {
            return false;
        }
        
        Long generateTime = captchaTimeCache.get(captchaId);
        if (generateTime == null || System.currentTimeMillis() - generateTime > CAPTCHA_EXPIRE_TIME) {
            // 清理过期的验证码
            captchaCache.remove(captchaId);
            captchaTimeCache.remove(captchaId);
            return false;
        }
        
        return true;
    }
}
