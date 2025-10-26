package com.mwt.oes.service;

import java.util.List;
import java.util.Map;

public interface TeacherPaperService {

    /*
      教师试卷管理
     */

    //获取所有试卷列表
    public List<Map<String, Object>> getPapersList();
    //获取所有科目
    public List<Map<String, Object>> getLangOptions();
    //根据试卷名称、科目、试卷类型进行搜索
    public List<Map<String, Object>> searchPapersList(String paperName, Integer langId, Integer paperType);
    //获取指定试卷的总分
    public int selectPaperScoreByPaperId(Integer paperId);
    //删除试卷
    public int deletePaper(Integer paperId);
    //获取试卷的详细题目信息
    public Map<String, Object> getPaperQueDetailByPaperId(Integer paperId, Integer totalNum);
    //随机组卷
    public int randomInsertPaperInfo(Map<String, Object> obj);
    //获取指定科目下的所有题目
    public Map<String, Object> getPaperQueDetailByLangId(Integer langId);
    //固定组卷
    public int fixedInsertPaperInfo(Map<String, Object> obj);
}
