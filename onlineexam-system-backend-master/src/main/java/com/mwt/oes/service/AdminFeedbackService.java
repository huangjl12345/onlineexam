package com.mwt.oes.service;

import com.mwt.oes.domain.StudentFeedback;

import java.util.List;
import java.util.Map;

public interface AdminFeedbackService {

    /*
      学生反馈
     */

    //获取所有学生反馈的列表。
    public List<Map<String, Object>> getFeedbacksList();
    //获取未回复反馈的数量
    public int getUnReplyCount();
    /*根据多个条件筛选反馈列表
    feedbackContent: 按反馈内容模糊搜索。
    stuName: 按学生姓名搜索。
    admAnswer: 按管理员的回复内容搜索。
    admName: 按处理的管理员姓名搜索。
    feedbackStatus: 按反馈状态筛选。*/
    public List<Map<String, Object>> searchFeedbacksList(String feedbackContent,
                                                         String stuName,
                                                         String admAnswer,
                                                         String admName,
                                                         String feedbackStatus);
    //根据反馈ID删除一条反馈记录
    public int deleteFeedback(Integer feedbackId);
    //回复反馈
    public int replyFeedback(StudentFeedback studentFeedback);
}
