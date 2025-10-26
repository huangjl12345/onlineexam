package com.mwt.oes.util;

import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Random;

/**
 * 图形验证码工具类
 * 用于生成和验证图形验证码
 */
@Component
public class CaptchaUtil {

    // 验证码字符集
    private static final String CAPTCHA_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    
    // 验证码长度
    private static final int CAPTCHA_LENGTH = 4;
    
    // 图片宽度
    private static final int IMAGE_WIDTH = 120;
    
    // 图片高度
    private static final int IMAGE_HEIGHT = 40;
    
    // 字体大小
    private static final int FONT_SIZE = 24;

    /**
     * 生成验证码图片
     * @return 包含验证码图片和答案的Map
     */
    public CaptchaResult generateCaptcha() {
        // 生成验证码字符串
        String captchaText = generateCaptchaText();
        
        // 创建图片
        BufferedImage image = createCaptchaImage(captchaText);
        
        // 转换为Base64
        String base64Image = imageToBase64(image);
        
        return new CaptchaResult(captchaText, base64Image);
    }

    /**
     * 生成验证码文本
     * @return 验证码字符串
     */
    private String generateCaptchaText() {
        Random random = new Random();
        StringBuilder captcha = new StringBuilder();
        
        for (int i = 0; i < CAPTCHA_LENGTH; i++) {
            int index = random.nextInt(CAPTCHA_CHARS.length());
            captcha.append(CAPTCHA_CHARS.charAt(index));
        }
        
        return captcha.toString();
    }

    /**
     * 创建验证码图片
     * @param captchaText 验证码文本
     * @return 验证码图片
     */
    private BufferedImage createCaptchaImage(String captchaText) {
        BufferedImage image = new BufferedImage(IMAGE_WIDTH, IMAGE_HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();
        
        // 设置抗锯齿
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 设置背景色
        g2d.setColor(getRandomColor(200, 250));
        g2d.fillRect(0, 0, IMAGE_WIDTH, IMAGE_HEIGHT);
        
        // 绘制干扰线
        drawInterferenceLines(g2d);
        
        // 绘制验证码文字
        drawCaptchaText(g2d, captchaText);
        
        // 绘制干扰点
        drawInterferenceDots(g2d);
        
        g2d.dispose();
        return image;
    }

    /**
     * 绘制干扰线
     * @param g2d 图形对象
     */
    private void drawInterferenceLines(Graphics2D g2d) {
        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            g2d.setColor(getRandomColor(160, 200));
            int x1 = random.nextInt(IMAGE_WIDTH);
            int y1 = random.nextInt(IMAGE_HEIGHT);
            int x2 = random.nextInt(IMAGE_WIDTH);
            int y2 = random.nextInt(IMAGE_HEIGHT);
            g2d.drawLine(x1, y1, x2, y2);
        }
    }

    /**
     * 绘制验证码文字
     * @param g2d 图形对象
     * @param captchaText 验证码文本
     */
    private void drawCaptchaText(Graphics2D g2d, String captchaText) {
        Random random = new Random();
        Font[] fonts = {
            new Font("Arial", Font.BOLD, FONT_SIZE),
            new Font("Courier", Font.BOLD, FONT_SIZE),
            new Font("Times New Roman", Font.BOLD, FONT_SIZE)
        };
        
        for (int i = 0; i < captchaText.length(); i++) {
            // 设置随机字体
            g2d.setFont(fonts[random.nextInt(fonts.length)]);
            
            // 设置随机颜色
            g2d.setColor(getRandomColor(20, 130));
            
            // 计算字符位置
            int x = 15 + i * 25;
            int y = 25 + random.nextInt(10) - 5;
            
            // 设置随机旋转角度
            double angle = (random.nextDouble() - 0.5) * 0.4;
            g2d.rotate(angle, x, y);
            
            // 绘制字符
            g2d.drawString(String.valueOf(captchaText.charAt(i)), x, y);
            
            // 恢复旋转
            g2d.rotate(-angle, x, y);
        }
    }

    /**
     * 绘制干扰点
     * @param g2d 图形对象
     */
    private void drawInterferenceDots(Graphics2D g2d) {
        Random random = new Random();
        for (int i = 0; i < 50; i++) {
            g2d.setColor(getRandomColor(100, 200));
            int x = random.nextInt(IMAGE_WIDTH);
            int y = random.nextInt(IMAGE_HEIGHT);
            g2d.fillOval(x, y, 2, 2);
        }
    }

    /**
     * 获取随机颜色
     * @param min 最小颜色值
     * @param max 最大颜色值
     * @return 随机颜色
     */
    private Color getRandomColor(int min, int max) {
        Random random = new Random();
        int r = min + random.nextInt(max - min);
        int g = min + random.nextInt(max - min);
        int b = min + random.nextInt(max - min);
        return new Color(r, g, b);
    }

    /**
     * 将图片转换为Base64字符串
     * @param image 图片对象
     * @return Base64字符串
     */
    private String imageToBase64(BufferedImage image) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);
            byte[] imageBytes = baos.toByteArray();
            return "data:image/png;base64," + Base64.getEncoder().encodeToString(imageBytes);
        } catch (IOException e) {
            throw new RuntimeException("验证码图片生成失败", e);
        }
    }

    /**
     * 验证码结果类
     */
    public static class CaptchaResult {
        private String captchaText;
        private String base64Image;

        public CaptchaResult(String captchaText, String base64Image) {
            this.captchaText = captchaText;
            this.base64Image = base64Image;
        }

        public String getCaptchaText() {
            return captchaText;
        }

        public void setCaptchaText(String captchaText) {
            this.captchaText = captchaText;
        }

        public String getBase64Image() {
            return base64Image;
        }

        public void setBase64Image(String base64Image) {
            this.base64Image = base64Image;
        }
    }
}
