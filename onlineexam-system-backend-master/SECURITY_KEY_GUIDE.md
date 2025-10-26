# JWT安全密钥配置指南

## 概述
本文档说明如何为JWT令牌生成和配置安全的签名密钥。

## 当前配置
项目已配置从`application.properties`文件中读取JWT相关配置：

```properties
# JWT配置
jwt.secret=U2FsdGVkX1+vupppZksvRf5pq5g5XjFRlipRkwB0K1Y=
jwt.expiration=86400000
jwt.refresh-expiration=604800000
jwt.header=Authorization
jwt.prefix=Bearer 
```

## 生成安全密钥的方法

### 方法1：使用Java代码生成
运行`SecureKeyGenerator.java`工具类：

```java
// 在IDE中运行main方法，或使用命令行
java -cp "target/classes" com.mwt.oes.util.SecureKeyGenerator
```

### 方法2：使用OpenSSL生成
```bash
# 生成256位随机密钥
openssl rand -base64 32

# 生成512位随机密钥
openssl rand -base64 64
```

### 方法3：使用在线工具
访问 https://generate-secret.vercel.app/32 生成32字节的随机密钥

## 安全建议

### 1. 密钥长度
- **最小长度**：256位（32字节）
- **推荐长度**：512位（64字节）
- **当前配置**：256位Base64编码密钥

### 2. 密钥管理
- ✅ **配置文件**：密钥存储在`application.properties`中
- ✅ **环境变量**：生产环境建议使用环境变量
- ✅ **密钥轮换**：定期更换密钥（建议每6个月）

### 3. 生产环境配置

#### 使用环境变量
```properties
# application.properties
jwt.secret=${JWT_SECRET_KEY:default_key_here}
```

#### 使用外部配置文件
```properties
# application-prod.properties
jwt.secret=${JWT_SECRET_KEY}
```

### 4. 密钥存储最佳实践

#### 开发环境
```properties
# application-dev.properties
jwt.secret=dev_secret_key_here
```

#### 生产环境
```bash
# 设置环境变量
export JWT_SECRET_KEY="your_production_secret_key_here"
```

## 密钥验证

### 检查密钥强度
```java
// 检查密钥长度
String secret = "your_secret_key";
System.out.println("密钥长度: " + secret.length() + " 字符");
System.out.println("Base64解码后长度: " + Base64.getDecoder().decode(secret).length + " 字节");
```

### 测试JWT功能
```java
// 测试密钥是否有效
JwtUtil jwtUtil = new JwtUtil();
String token = jwtUtil.generateToken("test", "student", "testuser");
boolean isValid = jwtUtil.validateToken(token);
System.out.println("JWT功能正常: " + isValid);
```

## 故障排除

### 常见问题

1. **密钥太短**
   - 错误：`InvalidKeyException: The specified key byte array is 0 bits`
   - 解决：使用至少256位的密钥

2. **密钥格式错误**
   - 错误：`IllegalArgumentException: Base64-encoded key bytes`
   - 解决：确保密钥是有效的Base64编码

3. **配置文件读取失败**
   - 错误：`Could not resolve placeholder 'jwt.secret'`
   - 解决：检查配置文件路径和格式

## 更新日志

- **v1.0.0** - 初始配置，使用硬编码密钥
- **v1.1.0** - 改为从配置文件读取密钥
- **v1.2.0** - 使用256位安全密钥，支持环境变量配置

## 安全检查清单

- [ ] 密钥长度至少256位
- [ ] 密钥使用强随机数生成
- [ ] 生产环境使用环境变量
- [ ] 定期轮换密钥
- [ ] 密钥不在代码中硬编码
- [ ] 配置文件权限设置正确
- [ ] 日志中不输出密钥信息
