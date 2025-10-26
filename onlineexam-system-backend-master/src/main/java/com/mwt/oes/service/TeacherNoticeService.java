package com.mwt.oes.service;

import com.mwt.oes.domain.TeacherNotice;

import java.util.List;
import java.util.Map;

public interface TeacherNoticeService {

    /*
      教师公告
     */

    //获取所有公告的列表
    public List<Map<String, Object>> getNoticesList();
    //根据公告内容和发布教师姓名进行模糊搜索
    public List<Map<String, Object>> searchNoticeInfo(String noticeContent, String teaName);
    //检查公告内容是否存在
    public boolean noticeContentIsExist(String noticeContent);
    //新增公告
    public int insertNoticeInfo(TeacherNotice teacherNotice);
    //更新公告
    public int updateNoticeInfo(TeacherNotice teacherNotice);
    //删除公告
    public int deleteNotice(Integer noticeId);
}
