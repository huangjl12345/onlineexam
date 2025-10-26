package com.mwt.oes.controller;

import com.mwt.oes.domain.Admin;
import com.mwt.oes.domain.AdminLoginRequest;
import com.mwt.oes.service.AdminSystemService;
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
@RequestMapping("/api/admin")
public class AdminSystemController {

    /*
      管理员登录退出
     */

    @Autowired
    private AdminSystemService adminSystemService;
    
    @Autowired
    private CaptchaService captchaService;

    @Autowired
    private JwtUtil jwtUtil;

    /*
        校验教师登录
     */

    @RequestMapping(value = "/adminLogin", method = RequestMethod.POST)
    public ServerResponse adminLogin(@RequestBody(required = false)AdminLoginRequest loginRequest,
                                       HttpServletRequest request){

        HttpSession session = request.getSession();

        String ano = loginRequest.getAno();
        String psw = loginRequest.getAdmPsw();
        String captchaId = loginRequest.getCaptchaId();
        String captchaCode = loginRequest.getCaptchaCode();
        
        if (ano == null || ano.equals(""))
            return ServerResponse.createByError("管理员号为空");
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

        //判断管理员号密码是否匹配
        List<Admin> resultList = adminSystemService.adminLogin(ano, psw);
        if (resultList != null && resultList.size() > 0){
            //更新最近登录时间
            Admin updateAdminObj = resultList.get(0);
            updateAdminObj.setAdmLastLoginTime(new Date());
            boolean isUpdate = adminSystemService.updateAdmin(updateAdminObj);
            if(isUpdate){
                //将登录成功后的管理员信息存入session
                session.setAttribute("admObj",updateAdminObj);
                
                //生成JWT令牌
                String token = jwtUtil.generateToken(
                    updateAdminObj.getAno(), 
                    "admin", 
                    updateAdminObj.getAdmName()
                );
                
                //创建返回数据，包含用户信息和令牌
                Map<String, Object> responseData = new HashMap<>();
                responseData.put("userInfo", updateAdminObj);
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
            return ServerResponse.createByError("管理员号或密码错误");
        }
    }

    /*
        管理员退出登录
     */

    @RequestMapping("/adminLogOut")
    public ServerResponse adminLogOut(HttpServletRequest request){
        HttpSession session = request.getSession();
        session.invalidate();
        return ServerResponse.createBySuccess("退出登录成功",null);
    }
}
