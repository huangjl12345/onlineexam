# JWT令牌认证使用说明

## 概述
本项目已集成JWT（JSON Web Token）令牌认证功能，用于替代传统的Session认证方式。

## 功能特性
- ✅ JWT令牌生成和验证
- ✅ 自动拦截器认证
- ✅ 令牌刷新功能
- ✅ 多用户类型支持（学生、教师、管理员）
- ✅ 跨域支持

## API接口

### 1. 登录接口（返回JWT令牌）

#### 学生登录
```
POST /api/student/checkStudentLogin
Content-Type: application/json

{
    "sno": "学号",
    "stuPsw": "密码"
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
            "stuEmail": "zhangsan@example.com",
            "stuPhone": "13800138000"
        },
        "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
    }
}
```

#### 教师登录
```
POST /api/teacher/teacherLogin
Content-Type: application/json

{
    "tno": "教工号",
    "teaPsw": "密码"
}
```

#### 管理员登录
```
POST /api/admin/adminLogin
Content-Type: application/json

{
    "ano": "管理员号",
    "admPsw": "密码"
}
```

### 2. 令牌刷新
```
POST /api/auth/refresh
Content-Type: application/json
Authorization: Bearer <当前令牌>

{
    "token": "当前令牌"
}
```

### 3. 令牌验证
```
POST /api/auth/validate
Content-Type: application/json

{
    "token": "要验证的令牌"
}
```

## 前端使用方式

### 1. 存储令牌
登录成功后，将返回的token存储到localStorage或sessionStorage中：

```javascript
// 登录成功后
localStorage.setItem('token', response.data.token);
localStorage.setItem('userInfo', JSON.stringify(response.data.userInfo));
```

### 2. 发送请求时携带令牌
在每次API请求的Header中添加Authorization字段：

```javascript
// 使用axios发送请求
axios.defaults.headers.common['Authorization'] = 'Bearer ' + localStorage.getItem('token');

// 或者单独设置
const response = await axios.get('/api/student/getStudentInfo', {
    headers: {
        'Authorization': 'Bearer ' + localStorage.getItem('token')
    }
});
```

### 3. 处理令牌过期
当收到401状态码时，说明令牌已过期，需要重新登录：

```javascript
// 响应拦截器
axios.interceptors.response.use(
    response => response,
    error => {
        if (error.response && error.response.status === 401) {
            // 清除本地存储的令牌
            localStorage.removeItem('token');
            localStorage.removeItem('userInfo');
            // 跳转到登录页面
            window.location.href = '/login';
        }
        return Promise.reject(error);
    }
);
```

## 配置说明

### JWT配置参数
在`application.properties`中可以配置JWT相关参数：

```properties
# JWT配置
jwt.secret=your_secret_key_here
jwt.expiration=86400000
jwt.refresh-expiration=604800000
jwt.header=Authorization
jwt.prefix=Bearer 
```

### 拦截器配置
JWT拦截器会自动拦截所有请求，除了以下路径：
- `/api/student/checkStudentLogin` - 学生登录
- `/api/student/studentRegister` - 学生注册
- `/api/student/studentFindPsw` - 学生找回密码
- `/api/teacher/teacherLogin` - 教师登录
- `/api/admin/adminLogin` - 管理员登录
- `/api/student/getRotationImages` - 轮播图
- `/api/student/getLanguagesInfo` - 编程语言信息
- `/api/student/getExamCalendar` - 考试日历
- `/static/**` - 静态资源
- `/profiles/**` - 头像文件
- `/actuator/**` - 健康检查

## 安全建议

1. **密钥管理**：生产环境中请使用更复杂的密钥，并定期更换
2. **HTTPS**：生产环境必须使用HTTPS传输
3. **令牌过期**：建议设置合理的令牌过期时间
4. **刷新令牌**：实现令牌刷新机制，避免频繁登录
5. **日志记录**：记录认证失败和异常情况

## 故障排除

### 常见问题

1. **401 Unauthorized**
   - 检查Authorization头是否正确设置
   - 确认令牌格式：`Bearer <token>`
   - 检查令牌是否过期

2. **令牌解析失败**
   - 检查令牌是否完整
   - 确认密钥配置正确
   - 检查令牌格式是否正确

3. **跨域问题**
   - 检查CORS配置
   - 确认前端域名在允许列表中

## 更新日志

- **v1.0.0** - 初始版本，支持基本的JWT认证功能
- 支持学生、教师、管理员三种用户类型
- 集成自动拦截器
- 提供令牌刷新功能
