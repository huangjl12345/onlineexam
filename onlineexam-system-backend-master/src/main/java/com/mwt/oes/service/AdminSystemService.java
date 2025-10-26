package com.mwt.oes.service;

import com.mwt.oes.domain.Admin;

import java.util.List;

public interface AdminSystemService {

    /*
      管理员
     */

    //管理员登录验证
    public List<Admin> adminLogin(String ano, String psw);
    //更新管理员信息
    public boolean updateAdmin(Admin admin);
}