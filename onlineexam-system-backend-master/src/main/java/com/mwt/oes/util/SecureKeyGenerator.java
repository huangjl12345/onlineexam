package com.mwt.oes.util;

import java.security.SecureRandom;
import java.util.Base64;

/**
 * 安全密钥生成器
 * 用于生成JWT签名密钥
 */
public class SecureKeyGenerator {

    /**
     * 生成安全的JWT签名密钥
     * @return Base64编码的密钥
     */
    public static String generateSecureKey() {
        // 生成256位（32字节）的随机密钥
        SecureRandom secureRandom = new SecureRandom();
        byte[] keyBytes = new byte[32];
        secureRandom.nextBytes(keyBytes);
        
        // 使用Base64编码
        return Base64.getEncoder().encodeToString(keyBytes);
    }

    /**
     * 生成指定长度的安全密钥
     * @param keyLength 密钥长度（字节）
     * @return Base64编码的密钥
     */
    public static String generateSecureKey(int keyLength) {
        SecureRandom secureRandom = new SecureRandom();
        byte[] keyBytes = new byte[keyLength];
        secureRandom.nextBytes(keyBytes);
        
        return Base64.getEncoder().encodeToString(keyBytes);
    }

    /**
     * 主方法，用于生成密钥
     */
    public static void main(String[] args) {
        System.out.println("生成的JWT密钥（256位）：");
        System.out.println(generateSecureKey());
        System.out.println();
        System.out.println("生成的JWT密钥（512位）：");
        System.out.println(generateSecureKey(64));
    }
}
