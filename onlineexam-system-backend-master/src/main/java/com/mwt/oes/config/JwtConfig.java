package com.mwt.oes.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * JWT配置类
 * 用于管理JWT相关的配置参数
 */
@Component
@ConfigurationProperties(prefix = "jwt")
public class JwtConfig {
    
    private String secret = "onlineexam_system_jwt_secret_key_2024_very_long_and_secure_key";
    private long expiration = 24 * 60 * 60 * 1000; // 24小时
    private long refreshExpiration = 7 * 24 * 60 * 60 * 1000; // 7天
    private String header = "Authorization";
    private String prefix = "Bearer ";

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public long getExpiration() {
        return expiration;
    }

    public void setExpiration(long expiration) {
        this.expiration = expiration;
    }

    public long getRefreshExpiration() {
        return refreshExpiration;
    }

    public void setRefreshExpiration(long refreshExpiration) {
        this.refreshExpiration = refreshExpiration;
    }

    public String getHeader() {
        return header;
    }

    public void setHeader(String header) {
        this.header = header;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }
}
