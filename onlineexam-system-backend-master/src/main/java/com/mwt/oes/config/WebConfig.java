package com.mwt.oes.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web配置类
 * 配置CORS和JWT拦截器
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private JwtAuthenticationInterceptor jwtAuthenticationInterceptor;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtAuthenticationInterceptor)
                .addPathPatterns("/**") // 拦截所有请求
                .excludePathPatterns(
                        // 登录相关接口
                        "/api/student/checkStudentLogin",
                        "/api/student/studentRegister", 
                        "/api/student/studentFindPsw",
                        "/api/teacher/teacherLogin",
                        "/api/admin/adminLogin",
                        
                        // 验证码相关接口
                        "/api/captcha/**",
                        
                        // 公开接口
                        "/api/student/getRotationImages",
                        "/api/student/getLanguagesInfo",
                        "/api/student/getExamCalendar",
                        
                        // 静态资源
                        "/static/**",
                        "/profiles/**",
                        
                        // 健康检查
                        "/actuator/**"
                );
    }
}
