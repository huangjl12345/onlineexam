package com.mwt.oes.service;

import com.mwt.oes.domain.Paper;
import com.mwt.oes.domain.ProgramingLanguage;
import com.mwt.oes.domain.StudentHomeRotationImg;
import com.mwt.oes.domain.StudentPaperScore;

import java.util.List;
import java.util.Map;

public interface StudentHomeService {

    /*
     考试流程
     */

    //获取首页轮播图
    public List<StudentHomeRotationImg> getRotationImages();
    //获取所有可用的考试科目列表，
    public List<ProgramingLanguage> getLanguagesInfo();
    //获取科目的详细信息
    public ProgramingLanguage getLanguageInfoById(Integer langId);
    //根据选择的科目，获取该科目下所有可用的试卷列表
    public List<Paper> getPapersInfo(Integer langId);
    //获取单个试卷的详细信息
    public Paper getPapersInfoByPaperId(Integer paperId);
    //获取试卷中各题型（单选、多选、判断、填空）的数量
    public Map<String, Integer> getPaperQueNumByPaperId(Integer paperId);
    //创建一条考试状态记录
    public int insertStudentPaperScore(StudentPaperScore studentPaperScore);
    //获取试卷中的所有单选题
    public List<Map<String, Object>> getSingleQueListByPaperId(Integer paperId);
    //获取试卷中的所有多选题
    public List<Map<String, Object>> getMultipleQueListByPaperId(Integer paperId);
    //获取试卷中的所有判断题
    public List<Map<String, Object>> getJudgeQueListByPaperId(Integer paperId);
    //获取试卷中的所有填空题
    public List<Map<String, Object>> getFillQueListByPaperId(Integer paperId);
    //一次性提交学生的所有答案、用时等信息，并计算和保存分数
    public int insertPaperAnswerAndPaperScore(String sno, Integer paperId, List<String> singleAnswers,
                                              List<List<String>> multipleAnswers, List<String> judgeAnswers,
                                              List<String> fillAnswers, int timeUsed);
    //获取学生当前试卷的作答状态
    public List<StudentPaperScore> getCurrentPaperStatus(String sno, Integer paperId);
    //获取学生的成绩报告
    public Map<String, Object> getScoreReport(String sno, Integer paperId);
}
