package com.mwt.oes.controller;

import com.mwt.oes.service.CaptchaService;
import com.mwt.oes.util.ServerResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 验证码控制器
 * 提供验证码生成和验证功能
 */
@CrossOrigin
@RestController
@RequestMapping("/api/captcha")
public class CaptchaController {

    @Autowired
    private CaptchaService captchaService;

    /**
     * 生成验证码
     * @return 验证码图片和ID
     */
    @RequestMapping(value = "/generate", method = RequestMethod.GET)
    public ServerResponse generateCaptcha() {
        try {
            Map<String, Object> result = captchaService.generateCaptcha();
            return ServerResponse.createBySuccess("验证码生成成功", result);
        } catch (Exception e) {
            return ServerResponse.createByError("验证码生成失败");
        }
    }

    /**
     * 验证验证码
     * @param captchaId 验证码ID
     * @param captchaCode 用户输入的验证码
     * @return 验证结果
     */
    @RequestMapping(value = "/verify", method = RequestMethod.POST)
    public ServerResponse verifyCaptcha(@RequestBody Map<String, String> request) {
        String captchaId = request.get("captchaId");
        String captchaCode = request.get("captchaCode");
        return captchaService.verifyCaptcha(captchaId, captchaCode);
    }

    /**
     * 刷新验证码
     * @param captchaId 原验证码ID
     * @return 新的验证码图片和ID
     */
    @RequestMapping(value = "/refresh", method = RequestMethod.POST)
    public ServerResponse refreshCaptcha(@RequestBody Map<String, String> request) {
        // 生成新的验证码
        return generateCaptcha();
    }
}
