# 图形验证码使用说明

## 概述
本项目已集成图形验证码功能，用于防止恶意登录和自动化攻击。验证码采用字母和数字组合，具有干扰线和干扰点，提高安全性。

## 功能特性
- ✅ 4位字母数字组合验证码
- ✅ 干扰线和干扰点
- ✅ 随机字体和颜色
- ✅ 5分钟过期时间
- ✅ 一次性使用（验证后自动删除）
- ✅ Base64图片格式
- ✅ 不区分大小写验证

## API接口

### 1. 生成验证码
```
GET /api/captcha/generate
```

**响应示例：**
```json
{
    "statu": 0,
    "msg": "验证码生成成功",
    "data": {
        "captchaId": "550e8400-e29b-41d4-a716-446655440000",
        "captchaImage": "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAA..."
    }
}
```

### 2. 验证验证码
```
POST /api/captcha/verify
Content-Type: application/json

{
    "captchaId": "550e8400-e29b-41d4-a716-446655440000",
    "captchaCode": "A3B7"
}
```

**响应示例：**
```json
{
    "statu": 0,
    "msg": "验证码验证成功",
    "data": null
}
```

### 3. 刷新验证码
```
POST /api/captcha/refresh
Content-Type: application/json

{
    "captchaId": "550e8400-e29b-41d4-a716-446655440000"
}
```

## 登录接口更新

### 学生登录（带验证码）
```
POST /api/student/checkStudentLogin
Content-Type: application/json

{
    "sno": "2021001001",
    "stuPsw": "password123",
    "captchaId": "550e8400-e29b-41d4-a716-446655440000",
    "captchaCode": "A3B7"
}
```

**响应示例：**
```json
{
    "statu": 0,
    "msg": "登录成功",
    "data": {
        "userInfo": {
            "sno": "2021001001",
            "stuName": "张三",
            "stuSex": "男",
            "stuEmail": "zhangsan@example.com"
        },
        "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
    }
}
```

## 前端集成示例

### 1. HTML结构
```html
<div class="login-form">
    <div class="form-group">
        <label>学号：</label>
        <input type="text" id="sno" placeholder="请输入学号">
    </div>
    <div class="form-group">
        <label>密码：</label>
        <input type="password" id="password" placeholder="请输入密码">
    </div>
    <div class="form-group">
        <label>验证码：</label>
        <div class="captcha-container">
            <input type="text" id="captchaCode" placeholder="请输入验证码">
            <img id="captchaImage" src="" alt="验证码" onclick="refreshCaptcha()">
            <button type="button" onclick="refreshCaptcha()">刷新</button>
        </div>
    </div>
    <button onclick="login()">登录</button>
</div>
```

### 2. JavaScript实现
```javascript
let captchaId = '';

// 页面加载时生成验证码
window.onload = function() {
    generateCaptcha();
};

// 生成验证码
async function generateCaptcha() {
    try {
        const response = await fetch('/api/captcha/generate');
        const result = await response.json();
        
        if (result.statu === 0) {
            captchaId = result.data.captchaId;
            document.getElementById('captchaImage').src = result.data.captchaImage;
        } else {
            alert('验证码生成失败：' + result.msg);
        }
    } catch (error) {
        console.error('生成验证码失败：', error);
        alert('验证码生成失败');
    }
}

// 刷新验证码
async function refreshCaptcha() {
    await generateCaptcha();
}

// 登录
async function login() {
    const sno = document.getElementById('sno').value;
    const password = document.getElementById('password').value;
    const captchaCode = document.getElementById('captchaCode').value;
    
    if (!sno || !password || !captchaCode) {
        alert('请填写完整信息');
        return;
    }
    
    if (!captchaId) {
        alert('请先生成验证码');
        return;
    }
    
    try {
        const response = await fetch('/api/student/checkStudentLogin', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                sno: sno,
                stuPsw: password,
                captchaId: captchaId,
                captchaCode: captchaCode
            })
        });
        
        const result = await response.json();
        
        if (result.statu === 0) {
            // 登录成功
            localStorage.setItem('token', result.data.token);
            localStorage.setItem('userInfo', JSON.stringify(result.data.userInfo));
            alert('登录成功');
            // 跳转到主页
            window.location.href = '/dashboard';
        } else {
            // 登录失败
            alert('登录失败：' + result.msg);
            // 刷新验证码
            await refreshCaptcha();
        }
    } catch (error) {
        console.error('登录失败：', error);
        alert('登录失败');
    }
}
```

### 3. CSS样式
```css
.captcha-container {
    display: flex;
    align-items: center;
    gap: 10px;
}

#captchaImage {
    width: 120px;
    height: 40px;
    border: 1px solid #ddd;
    cursor: pointer;
}

#captchaCode {
    width: 100px;
    padding: 5px;
    border: 1px solid #ddd;
}

button {
    padding: 5px 10px;
    background-color: #007bff;
    color: white;
    border: none;
    cursor: pointer;
}

button:hover {
    background-color: #0056b3;
}
```

## 配置说明

### 验证码参数
在`CaptchaUtil.java`中可以配置验证码参数：

```java
// 验证码字符集
private static final String CAPTCHA_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

// 验证码长度
private static final int CAPTCHA_LENGTH = 4;

// 图片尺寸
private static final int IMAGE_WIDTH = 120;
private static final int IMAGE_HEIGHT = 40;

// 字体大小
private static final int FONT_SIZE = 24;
```

### 过期时间配置
在`CaptchaService.java`中配置过期时间：

```java
// 验证码过期时间（5分钟）
private static final long CAPTCHA_EXPIRE_TIME = 5 * 60 * 1000;
```

## 安全特性

### 1. 防暴力破解
- 验证码一次性使用，验证后自动删除
- 5分钟过期时间，防止重放攻击
- 随机字符和干扰元素，提高识别难度

### 2. 防自动化
- 干扰线和干扰点
- 随机字体和颜色
- 字符旋转和位置变化

### 3. 用户体验
- 不区分大小写验证
- 点击图片可刷新验证码
- 清晰的错误提示

## 故障排除

### 常见问题

1. **验证码图片不显示**
   - 检查Base64格式是否正确
   - 确认图片数据完整性
   - 检查浏览器控制台错误

2. **验证码验证失败**
   - 确认验证码ID是否正确
   - 检查验证码是否过期
   - 确认输入不区分大小写

3. **验证码生成失败**
   - 检查服务器日志
   - 确认依赖库是否正确
   - 检查内存使用情况

### 调试方法

1. **检查验证码ID**
```javascript
console.log('当前验证码ID:', captchaId);
```

2. **检查验证码图片**
```javascript
console.log('验证码图片:', document.getElementById('captchaImage').src);
```

3. **检查网络请求**
```javascript
// 在浏览器开发者工具的Network标签中查看请求和响应
```

## 更新日志

- **v1.0.0** - 初始版本，支持基本验证码功能
- 支持4位字母数字组合
- 集成干扰线和干扰点
- 支持一次性使用和过期机制
- 集成到学生登录流程

## 最佳实践

1. **用户体验**
   - 提供刷新按钮和点击图片刷新
   - 清晰的错误提示信息
   - 合理的验证码长度

2. **安全性**
   - 定期清理过期验证码
   - 限制验证码生成频率
   - 记录验证失败日志

3. **性能优化**
   - 使用缓存存储验证码
   - 异步生成验证码图片
   - 合理设置过期时间
