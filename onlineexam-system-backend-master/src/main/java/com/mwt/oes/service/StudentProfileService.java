package com.mwt.oes.service;

import com.mwt.oes.domain.StudentFeedback;
import com.mwt.oes.domain.TeacherNotice;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface StudentProfileService {

    /*
      学生功能
     */

    //提交反馈
    public int studentSendFeedback(String content, Date createTime, String sno, String stuName);
    //获取当前学生特定状态的反馈数量，获取有多少条新反馈回复还未查看
    public int getAdminReplyCount(String sno, String feedbackStatus);
    //批量更新该学生所有反馈的状态
    public int updateFeedbackStatusBySno(String sno, String feedbackStatus);
    //根据学号和反馈状态，查询该学生的反馈列表
    public List<StudentFeedback> getFeedbackInfoBySno(String sno, String feedbackStatus);
    //获取所有教师发布的公告
    public List<TeacherNotice> getTeacherNotice();
    //获取考试成绩记录
    public List<Map<String, Object>> getPaperScoreInfoBySno(String sno);
}
