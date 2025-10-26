package com.mwt.oes.domain;

/**
 * 管理员登录请求DTO
 * 包含管理员信息和验证码信息
 */
public class AdminLoginRequest {
    private String ano;
    private String admPsw;
    private String captchaId;
    private String captchaCode;

    public AdminLoginRequest() {}

    public AdminLoginRequest(String ano, String admPsw, String captchaId, String captchaCode) {
        this.ano = ano;
        this.admPsw = admPsw;
        this.captchaId = captchaId;
        this.captchaCode = captchaCode;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public String getAdmPsw() {
        return admPsw;
    }

    public void setAdmPsw(String admPsw) {
        this.admPsw = admPsw;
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
