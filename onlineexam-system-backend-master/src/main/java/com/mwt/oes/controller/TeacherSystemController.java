package com.mwt.oes.controller;

import com.mwt.oes.domain.Teacher;
import com.mwt.oes.domain.TeacherLoginRequest;
import com.mwt.oes.service.TeacherSystemService;
import com.mwt.oes.service.CaptchaService;
import com.mwt.oes.util.JwtUtil;
import com.mwt.oes.util.ServerResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/api/teacher")
public class TeacherSystemController {

    /*
      教师登录退出
     */

    @Autowired
    private TeacherSystemService teacherSystemService;
    
    @Autowired
    private CaptchaService captchaService;

    @Autowired
    private JwtUtil jwtUtil;

    @RequestMapping("/getTeaHuPsw")
    public ServerResponse getTeaHuPsw(@RequestParam("tno") String tno){
        String teaHuPsw = teacherSystemService.getTeaHuPsw(tno);
        return ServerResponse.createBySuccess("获取胡老师密码成功",teaHuPsw);
    }

    /*
        校验教师登录
     */
    @RequestMapping(value = "/teacherLogin", method = RequestMethod.POST)
    public ServerResponse teacherLogin(@RequestBody(required = false)TeacherLoginRequest loginRequest,
                                       HttpServletRequest request){

        HttpSession session = request.getSession();

        String tno = loginRequest.getTno();
        String psw = loginRequest.getTeaPsw();
        String captchaId = loginRequest.getCaptchaId();
        String captchaCode = loginRequest.getCaptchaCode();
        
        if (tno == null || tno.equals(""))
            return ServerResponse.createByError("教工号为空");
        if (psw == null || psw.equals(""))
            return ServerResponse.createByError("密码为空");
        if (captchaId == null || captchaId.isEmpty())
            return ServerResponse.createByError("验证码ID不能为空");
        if (captchaCode == null || captchaCode.isEmpty())
            return ServerResponse.createByError("验证码不能为空");

        // 验证验证码
        ServerResponse captchaResult = captchaService.verifyCaptcha(captchaId, captchaCode);
        if (captchaResult.getStatu() != 0) {
            return captchaResult;
        }

        //判断教工号密码是否匹配
        List<Teacher> resultList = teacherSystemService.teacherLogin(tno, psw);
        if (resultList != null && resultList.size() > 0){
            //更新最近登录时间
            Teacher updateTeacherObj = resultList.get(0);
            updateTeacherObj.setTeaLastLoginTime(new Date());
            boolean isUpdate = teacherSystemService.updateTeacher(updateTeacherObj);
            if(isUpdate){
                //将登录成功后的教师信息存入session
                session.setAttribute("teaObj",updateTeacherObj);
                
                //生成JWT令牌
                String token = jwtUtil.generateToken(
                    updateTeacherObj.getTno(), 
                    "teacher", 
                    updateTeacherObj.getTeaName()
                );
                
                //创建返回数据，包含用户信息和令牌
                Map<String, Object> responseData = new HashMap<>();
                responseData.put("userInfo", updateTeacherObj);
                responseData.put("token", token);
                
                //返回给前台json数据
                return ServerResponse.createBySuccess("登录成功", responseData);
            }
            //更新最近登录时间失败
            else {
                return ServerResponse.createByError("登录失败，后台数据库更新最近登录时间错误");
            }
        }
        else {
            return ServerResponse.createByError("教工号或密码错误");
        }
    }

    /*
        教师退出登录
     */
    @RequestMapping("/teacherLogOut")
    public ServerResponse teacherLogOut(HttpServletRequest request){
        HttpSession session = request.getSession();
        session.invalidate();
        return ServerResponse.createBySuccess("退出登录成功",null);
    }
}
