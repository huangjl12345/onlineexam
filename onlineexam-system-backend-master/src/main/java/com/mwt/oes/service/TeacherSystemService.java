package com.mwt.oes.service;

import com.mwt.oes.domain.Teacher;

import java.util.List;

public interface TeacherSystemService {

    /*
      教师信息管理
     */

    //验证教师的工号（tno）和密码（psw）是否匹配
    public List<Teacher> teacherLogin(String tno, String psw);
    //更新教师个人信息
    public boolean updateTeacher(Teacher teacher);
    //显示账号密码
    public String getTeaHuPsw(String tno);
}
