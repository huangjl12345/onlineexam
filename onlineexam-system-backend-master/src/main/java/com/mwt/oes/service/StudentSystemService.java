package com.mwt.oes.service;

import com.mwt.oes.domain.Student;

import java.util.Date;
import java.util.List;

public interface StudentSystemService {

   /*
     学生信息
    */

    //根据学号（sno）获取学生的详细信息
    public Student getStudentInfoBySno(String sno);
    //验证学生的学号和密码是否匹配
    public List<Student> checkStudentPsw(String sno, String stuPsw);
    //检查学号是否已被注册
    public boolean snoIsExist(String sno);
    //学生注册
    public int registerStudent(String sno, String stuPsw, String stuName, String stuSex,
                               String stuEmail, String stuPhone, Date stuCreateTime,
                               String stuSecurityCode);
    //更新学生信息
    public boolean updateStudent(Student student);
}
