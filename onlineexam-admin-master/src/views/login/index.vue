<template>
  <div class="login-container">
    <el-form ref="loginForm" :model="loginForm" :rules="loginRules" class="login-form" auto-complete="on" label-position="left">
      <h3 class="title">在线考试系统管理员端</h3>
      <el-form-item prop="username">
        <span class="svg-container">
          <svg-icon icon-class="user" />
        </span>
        <el-input v-model="loginForm.username" name="username" type="text" auto-complete="on" placeholder="请输入管理员号" />
      </el-form-item>
      <el-form-item prop="password">
        <span class="svg-container">
          <svg-icon icon-class="password" />
        </span>
        <el-input
          :type="pwdType"
          v-model="loginForm.password"
          name="password"
          auto-complete="on"
          placeholder="请输入密码"
          @keyup.enter.native="handleLogin" />
        <span class="show-pwd" @click="showPwd">
          <svg-icon :icon-class="pwdType === 'password' ? 'eye' : 'eye-open'" />
        </span>
      </el-form-item>
      
      <!-- 验证码输入区域 -->
      <el-form-item prop="captchaCode">
        <span class="svg-container">
          <svg-icon icon-class="captcha" />
        </span>
        <el-input
          v-model="loginForm.captchaCode"
          name="captchaCode"
          placeholder="请输入验证码"
          style="width: 60%;"
          @keyup.enter.native="handleLogin" />
        <div class="captcha-image-container">
          <img :src="captchaImage" alt="验证码" @click="refreshCaptcha" class="captcha-image">
          <el-button type="text" @click="refreshCaptcha" class="refresh-btn">刷新</el-button>
        </div>
      </el-form-item>
      
      <el-form-item>
        <el-button :loading="loading" type="primary" style="width:100%;" @click.native.prevent="handleLogin">
          登录
        </el-button>
      </el-form-item>
      <div class="tips">
        <span style="margin-right:20px;">管理员号: 123456</span>
        <span> 密码: 123456</span>
      </div>
    </el-form>
  </div>
</template>

<script>
import { reqLogin } from '@/api/login'
import { setStore } from '@/utils/mUtils'
export default {
  name: 'Login',
  data() {
    const validateUsername = (rule, value, callback) => {
      if (value.length !== 6) {
        callback(new Error('请输入6位数字的管理员号'))
      } else {
        callback()
      }
    }
    const validatePass = (rule, value, callback) => {
      if (value.length < 6) {
        callback(new Error('密码不能小于6位'))
      } else {
        callback()
      }
    }
    return {
      loginForm: {
        username: '',
        password: '',
        captchaCode: ''
      },
      loginRules: {
        username: [{ required: true, trigger: 'blur', validator: validateUsername }],
        password: [{ required: true, trigger: 'blur', validator: validatePass }]
      },
      loading: false,
      pwdType: 'password',
      redirect: undefined,
      captchaId: '',
      captchaImage: ''
    }
  },
  watch: {
    $route: {
      handler: function(route) {
        this.redirect = route.query && route.query.redirect
      },
      immediate: true
    }
  },
  mounted() {
    // 页面加载时生成验证码
    this.generateCaptcha()
  },
  methods: {
    showPwd() {
      if (this.pwdType === 'password') {
        this.pwdType = ''
      } else {
        this.pwdType = 'password'
      }
    },
    // 生成验证码
    async generateCaptcha() {
      try {
        const response = await fetch('http://localhost:8080/api/captcha/generate')
        const result = await response.json()
        
        if (result.statu === 0) {
          this.captchaId = result.data.captchaId
          this.captchaImage = result.data.captchaImage
        } else {
          this.$message.error('验证码生成失败：' + result.msg)
        }
      } catch (error) {
        console.error('生成验证码失败：', error)
        this.$message.error('验证码生成失败')
      }
    },
    // 刷新验证码
    async refreshCaptcha() {
      await this.generateCaptcha()
    },
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true
          this.adminLogin()
        } else {
          // console.log('提交错误!!')
          return false
        }
      })
    },
    async adminLogin() {
      // 验证必填字段
      if (!this.loginForm.username || !this.loginForm.password || !this.loginForm.captchaCode) {
        this.loading = false
        this.$message({
          message: '请填写完整信息',
          type: 'warning'
        })
        return
      }
      
      if (!this.captchaId) {
        this.loading = false
        this.$message({
          message: '请先生成验证码',
          type: 'warning'
        })
        return
      }
      
      const result = await reqLogin(this.loginForm.username, this.loginForm.password, this.captchaId, this.loginForm.captchaCode)
      if (result.statu === 0) {
        this.loading = false
        const { userInfo, token } = result.data
        this.$store.dispatch('recordUserInfo', userInfo)
        // 将userInfo存入localSession
        setStore('adminInfo', userInfo)
        // 存储token
        setStore('adminToken', token)
        this.$message({
          message: result.msg,
          type: 'success'
        })
        this.$router.push({ path: this.redirect || '/' })
      } else {
        this.loading = false
        this.$message({
          message: result.msg,
          type: 'warning'
        })
        // 登录失败后刷新验证码
        await this.refreshCaptcha()
      }
    }
  }
}
</script>

<style rel="stylesheet/scss" lang="scss" type="text/scss">
$bg:#2d3a4b;
$light_gray:#eee;

/* reset element-ui css */
.login-container {
  .el-input {
    display: inline-block;
    height: 47px;
    width: 85%;
    input {
      background: transparent;
      border: 0px;
      -webkit-appearance: none;
      border-radius: 0px;
      padding: 12px 5px 12px 15px;
      color: $light_gray;
      height: 47px;
      &:-webkit-autofill {
        -webkit-box-shadow: 0 0 0px 1000px $bg inset !important;
        -webkit-text-fill-color: #fff !important;
      }
    }
  }
  .el-form-item {
    border: 1px solid rgba(255, 255, 255, 0.1);
    background: rgba(0, 0, 0, 0.1);
    border-radius: 5px;
    color: #454545;
  }
}

</style>

<style type="text/scss" rel="stylesheet/scss" lang="scss" scoped>
$bg:#2d3a4b;
$dark_gray:#889aa4;
$light_gray:#eee;
.login-container {
  position: fixed;
  height: 100%;
  width: 100%;
  background-color: $bg;
  background-image: url("http://qiniu.maweitao.top/backend-bg-img-min.png");
  background-repeat: no-repeat;
  background-size: 100% 100%;
  .login-form {
    position: absolute;
    left: 0;
    right: 0;
    width: 520px;
    max-width: 100%;
    padding: 35px 35px 15px 35px;
    margin: 120px auto;
    background-color: rgba(0,0,0,.5);
    border-radius: 20px;
  }
  .tips {
    font-size: 14px;
    color: #fff;
    margin-bottom: 10px;
    span {
      &:first-of-type {
        margin-right: 16px;
      }
    }
  }
  .svg-container {
    padding: 6px 5px 6px 15px;
    color: $dark_gray;
    vertical-align: middle;
    width: 30px;
    display: inline-block;
  }
  .title {
    font-size: 26px;
    font-weight: 400;
    color: $light_gray;
    margin: 0px auto 40px auto;
    text-align: center;
    font-weight: bold;
  }
  .show-pwd {
    position: absolute;
    right: 10px;
    top: 7px;
    font-size: 16px;
    color: $dark_gray;
    cursor: pointer;
    user-select: none;
  }
  .captcha-image-container {
    display: flex;
    align-items: center;
    gap: 10px;
    margin-top: 10px;
    .captcha-image {
      width: 120px;
      height: 40px;
      border: 1px solid #ddd;
      cursor: pointer;
      border-radius: 4px;
    }
    .refresh-btn {
      color: #409EFF;
      font-size: 12px;
      padding: 0;
      &:hover {
        color: #66b1ff;
      }
    }
  }
}
</style>
