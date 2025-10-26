package com.mwt.oes.service;

import java.util.List;
import java.util.Map;

public interface StudentSearchService {

    //根据关键词搜索试卷
    public List<Map<String, Object>> getSearchPapers(String keyword);
}
