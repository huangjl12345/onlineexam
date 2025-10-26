package com.mwt.oes.service;

import com.mwt.oes.domain.Student;

import java.util.List;
import java.util.Map;

public interface TeacherStudentService {

    /*
      学生管理、成绩管理
     */

    //获取所有学生的基本信息列表
    public List<Student> getStudentsList();
    //更新学生信息
    public int updateStudentInfo(Student student);
    //根据学号、姓名、性别等条件搜索学生
    public List<Student> searchStudentInfo(String sno, String stuName, String stuSex);
    //新增学生
    public int insertStudentInfo(Student student);
    //批量新增学生
    public Map<String, Object> insertStudentInfoList(List<Map<String, Object>> studentList);

    //获取所有学生的所有考试成绩记录
    public List<Map<String, Object>> getScoresList();
    //获取所有试卷列表
    public List<Map<String, Object>> getPapersList();
    //删除成绩记录
    public int deleteScore(String sno, Integer paperId);
    //根据学号和试卷ID筛选成绩
    public List<Map<String, Object>> searchScoresList(String sno, Integer paperId);
    //获取指定试卷的成绩分析图表数据
    public Map<String, Object> getChartData(Integer paperId);
}
