package com.mwt.oes.service;

import com.mwt.oes.domain.ProgramingLanguage;

import java.util.List;
import java.util.Map;

public interface AdminSubjectService {

    /*
      考试科目
     */

    //获取所有考试科目的列表
    public List<Map<String, Object>> getSubjectsList();
    //根据多个条件筛选科目列表
    public List<Map<String, Object>> searchSubjectsList(String langName, String langDesc,
                                                        String langCreatedBy, String isRecommend);
    //新增考试科目
    public int insertSubjectInfo(ProgramingLanguage programingLanguage);
    //更新科目信息
    public int updateSubjectInfo(ProgramingLanguage programingLanguage);
    //删除科目
    public int deleteSubject(Integer langId);
}
