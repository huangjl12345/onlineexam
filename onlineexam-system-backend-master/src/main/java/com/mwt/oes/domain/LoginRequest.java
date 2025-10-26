package com.mwt.oes.domain;

/**
 * 登录请求DTO
 * 包含用户信息和验证码信息
 */
public class LoginRequest {
    private String sno;
    private String stuPsw;
    private String captchaId;
    private String captchaCode;

    public LoginRequest() {}

    public LoginRequest(String sno, String stuPsw, String captchaId, String captchaCode) {
        this.sno = sno;
        this.stuPsw = stuPsw;
        this.captchaId = captchaId;
        this.captchaCode = captchaCode;
    }

    public String getSno() {
        return sno;
    }

    public void setSno(String sno) {
        this.sno = sno;
    }

    public String getStuPsw() {
        return stuPsw;
    }

    public void setStuPsw(String stuPsw) {
        this.stuPsw = stuPsw;
    }

    public String getCaptchaId() {
        return captchaId;
    }

    public void setCaptchaId(String captchaId) {
        this.captchaId = captchaId;
    }

    public String getCaptchaCode() {
        return captchaCode;
    }

    public void setCaptchaCode(String captchaCode) {
        this.captchaCode = captchaCode;
    }
}
