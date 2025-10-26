package com.mwt.oes.service;

import com.mwt.oes.domain.StudentHomeRotationImg;

import java.util.List;
import java.util.Map;

public interface AdminRotationImgService {

    /*
      学生首页轮播图
     */

    //获取所有轮播图的信息列表
    public List<Map<String, Object>> getRotationImgsList();
    //根据条件筛选轮播图
    public List<Map<String, Object>> searchRotationImgsList(String imgTitle, String admName);
    //新增轮播图
    public int insertRotationImgInfo(StudentHomeRotationImg studentHomeRotationImg);
    //更新轮播图信息
    public int updateRotationImgInfo(StudentHomeRotationImg studentHomeRotationImg);
    //根据图片ID删除轮播图
    public int deleteRotationImgInfo(Integer imgId);
}
