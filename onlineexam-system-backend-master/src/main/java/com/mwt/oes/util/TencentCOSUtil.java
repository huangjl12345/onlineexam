package com.mwt.oes.util;

import com.qcloud.cos.COSClient;
import com.qcloud.cos.ClientConfig;
import com.qcloud.cos.auth.BasicCOSCredentials;
import com.qcloud.cos.auth.COSCredentials;
import com.qcloud.cos.model.*;
import com.qcloud.cos.region.Region;

import java.io.ByteArrayInputStream;
import java.net.URL;

public class TencentCOSUtil {

    /*
      腾讯云对象存储（COS）工具类。封装了图片上传和删除这两个核心功能
     */

    // 1. 初始化用户身份信息（secretId, secretKey）
    private static final String SECRET_ID = "AKIDBFAvUq0zmNlz1qVydCdwDWdaQ6au24AD";
    private static final String SECRET_KEY = "0qYqvqa8WlrlSxJVXO4aHsMgpnbDfw2j";

    // 2. 设置 bucket 的名称，格式为 BucketName-APPID
    private static final String BUCKET_NAME = "onlineexam_system-1250000000"; // !!! 重要：请替换成你自己的存储桶名称

    // 3. 设置 bucket 所在地域，例如 ap-guangzhou 表示广州地域
    private static final String REGION = "ap-guangzhou"; // !!! 重要：请替换成你自己的存储桶所在地域

    // COS 客户端实例（单例模式，线程安全）
    private static volatile COSClient cosClient;

    // 获取 COS 客户端实例
    private static COSClient getCosClient() {
        if (cosClient == null) {
            synchronized (TencentCOSUtil.class) {
                if (cosClient == null) {
                    // 初始化身份信息
                    COSCredentials cred = new BasicCOSCredentials(SECRET_ID, SECRET_KEY);
                    // 设置 bucket 的区域
                    ClientConfig clientConfig = new ClientConfig(new Region(REGION));
                    // 生成 cos 客户端
                    cosClient = new COSClient(cred, clientConfig);
                }
            }
        }
        return cosClient;
    }

    /**
     * 上传字节数组到 COS
     * @param data      文件的字节数组
     * @param key       文件在 COS 上的唯一名称 (例如: images/avatar.jpg)
     * @return          文件的访问 URL
     */
    public static String put64image(byte[] data, String key) {
        COSClient cosclient = getCosClient();
        try {
            // 创建上传对象的元数据
            ObjectMetadata metadata = new ObjectMetadata();
            metadata.setContentLength(data.length);

            // 上传文件流（字节数组转输入流）
            PutObjectRequest putObjectRequest = new PutObjectRequest(BUCKET_NAME, key, new ByteArrayInputStream(data), metadata);

            // 执行上传
            PutObjectResult putObjectResult = cosclient.putObject(putObjectRequest);

            // 拼接返回的 URL
            // 注意：这里需要你的存储桶配置了公有读私有写权限，或者通过生成预签名URL访问
            // 简单拼接方式（适用于公有读）
            return String.format("https://%s.cos.%s.myqcloud.com/%s", BUCKET_NAME, REGION, key);

        } catch (Exception e) {
            System.err.println("上传文件到腾讯云COS失败：" + e.getMessage());
            e.printStackTrace();
            return null; // 或者抛出异常
        }
    }

    /**
     * 根据 URL 删除 COS 上的文件
     * @param imgSrc    文件的完整访问 URL
     */
    public static void deleteImage(String imgSrc) {
        COSClient cosclient = getCosClient();
        try {
            // 从 URL 中解析出 key
            // URL 格式: https://BUCKET_NAME.cos.REGION.myqcloud.com/KEY
            String key = imgSrc.substring(imgSrc.lastIndexOf('/') + 1);
            
            // 指定要删除的 bucket 和 object key
            cosclient.deleteObject(BUCKET_NAME, key);
            System.out.println("删除文件成功: " + key);
        } catch (Exception e) {
            System.err.println("从腾讯云COS删除文件失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
}
