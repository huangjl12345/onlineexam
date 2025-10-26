package com.mwt.oes.domain;

/**
 * 教师登录请求DTO
 * 包含教师信息和验证码信息
 */
public class TeacherLoginRequest {
    private String tno;
    private String teaPsw;
    private String captchaId;
    private String captchaCode;

    public TeacherLoginRequest() {}

    public TeacherLoginRequest(String tno, String teaPsw, String captchaId, String captchaCode) {
        this.tno = tno;
        this.teaPsw = teaPsw;
        this.captchaId = captchaId;
        this.captchaCode = captchaCode;
    }

    public String getTno() {
        return tno;
    }

    public void setTno(String tno) {
        this.tno = tno;
    }

    public String getTeaPsw() {
        return teaPsw;
    }

    public void setTeaPsw(String teaPsw) {
        this.teaPsw = teaPsw;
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
