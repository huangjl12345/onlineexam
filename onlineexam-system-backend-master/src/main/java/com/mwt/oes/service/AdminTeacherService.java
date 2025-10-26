package com.mwt.oes.service;

import com.mwt.oes.domain.Teacher;

import java.util.List;
import java.util.Map;

public interface AdminTeacherService {

    /*
      管理教师信息
     */

    //批量新增教师信息
    public Map<String, Object> insertTeacherInfoList(List<Map<String, Object>> teacherList);
    //检查教师工号（tno）是否存在
    public boolean tnoIsExist(String tno);
    //获取所有教师的列表
    public List<Teacher> getTeachersList();
    //更新单个教师的信息
    public int updateTeacherInfo(Teacher teacher);
    //根据工号、姓名、性别等条件搜索教师
    public List<Teacher> searchTeacherInfo(String tno, String teaName, String teaSex);
    //新增教师
    public int insertTeacherInfo(Teacher teacher);
}
