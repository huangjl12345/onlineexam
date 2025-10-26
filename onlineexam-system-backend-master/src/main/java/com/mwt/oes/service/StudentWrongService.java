package com.mwt.oes.service;

import com.mwt.oes.domain.StudentPaperAnswer;

import java.util.List;
import java.util.Map;

public interface StudentWrongService {

    /*
      错题本、收藏夹
     */

    //获取所有有错题的试卷列表
    public List<Map<String, Object>> getWrongAllPapers(String sno);
    //获取指定科目下的错题试卷列表
    public List<Map<String, Object>> getWrongPapersByLangId(String sno, Integer langId);
    //按照单选题、多选题、判断题、填空题类型查看错题本
    public List<Map<String, Object>> getSingleQueListByWrongPaperId(String sno, Integer paperId);
    public List<Map<String, Object>> getMultipleQueListByWrongPaperId(String sno, Integer paperId);
    public List<Map<String, Object>> getJudgeQueListByWrongPaperId(String sno, Integer paperId);
    public List<Map<String, Object>> getFillQueListByWrongPaperId(String sno, Integer paperId);
    //切换题目收藏状态
    public int updatePaperAnswerIsCollect(StudentPaperAnswer studentPaperAnswer);
    //获取收藏的所有题目
    public List<Map<String, Object>> getAllCollections(String sno);
    //根据题目类型筛选收藏的题目
    public List<Map<String, Object>> getCollectionsById(String sno, Integer queType);
    //按照单选题、多选题、判断题、填空题类型查看收藏夹
    public Map<String, Object> getSingleByAnswerId(Integer answerId);
    public Map<String, Object> getMultipleByAnswerId(Integer answerId);
    public Map<String, Object> getJudgeByAnswerId(Integer answerId);
    public Map<String, Object> getFillByAnswerId(Integer answerId);
}
