package com.situ.controller;

import com.situ.dto.ResultData;
import com.situ.pojo.User;
import com.situ.service.User_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/User")
public class User_Controller extends BaseController<User> {

    @Autowired
    User_service service;


    @PostMapping("login")
    public ResultData login(User u, HttpSession session){
        return service.login(u,session);
    }

    @PostMapping("mobileLogin")
    public ResultData mobileLogin(@RequestBody User u, HttpSession session){
        return service.login(u,session);
    }

    @PostMapping("updatepass")
    public ResultData updatepass(String pass,String pass1,String pass2,HttpSession session){
        return service.updatepass(pass,pass1,pass2,session);
    }

    @RequestMapping("self")
    public Object self(HttpSession session) throws Exception{
        return session.getAttribute("user");
    }

    @RequestMapping("outlogin")
    public void outlogin(HttpSession session, HttpServletResponse resp) throws Exception{
        session.removeAttribute("user");
        resp.sendRedirect("/login.html");
    }


    @PostMapping("register")
    public ResultData register(User u) {
        return service.register(u);
    }


    @RequestMapping("updateAvatar")
    public ResultData updateAvatar(int id, String pic) {
        try {
            return service.updateAvatar(id, pic);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResultData(-1, "头像更新失败");
        }
    }


}