package com.situ.serviceImpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.situ.dto.ResultData;
import com.situ.mapper.User_Mapper;
import com.situ.pojo.User;
import com.situ.service.User_service;
import com.situ.utils.DateUtils;
import com.situ.utils.Md5Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.util.List;

@Service("user_service")
public class User_serviceImpl extends BaseServiceImpl<User> implements User_service {

    private User_Mapper mapper;


    @Autowired
    public User_serviceImpl(User_Mapper mapper) {
        super.setMapper(mapper);
        this.mapper = mapper;
    }

    @Override
    public void insert(User u){
        u.setCreatedate(DateUtils.getNowtime());
        u.setPass(Md5Utils.md5("123"));
        super.insert(u);
    }

    @Override
    public ResultData login(User u, HttpSession session){
        List<User> list = mapper.selectList(new QueryWrapper<User>().eq("isdel",0).eq("name",u.getName()));
        if(list.size()!=1) return new ResultData(-1,"用户异常");
        User o=list.get(0);
        if(o.getStatus()==1)return new ResultData(-2,"用户权限异常");
        u.setPass(Md5Utils.md5(u.getPass()));
        if (!o.getPass().equals(u.getPass()))return new ResultData(-2,"用户密码错误");
        session.setMaxInactiveInterval(1000);
        session.setAttribute("user",o);
        return new ResultData(1);
    }

    @Override
    public ResultData register(User u) {
        // 检查用户名是否已存在
        List<User> existingUsers = mapper.selectList(new QueryWrapper<User>().eq("name", u.getName()));
        if (existingUsers.size() > 0) {
            return new ResultData(-1, "用户名已存在");
        }


        u.setCreatedate(DateUtils.getNowtime());
        u.setPass(Md5Utils.md5(u.getPass()));
        u.setStatus(0);
        u.setPower(1);
        u.setDepartment_id(1);

        int result = mapper.insert(u);
        if (result > 0) {
            return new ResultData(1, "注册成功");
        } else {
            return new ResultData(-2, "注册失败");
        }
    }

    @Override
    public ResultData updateAvatar(int id, String pic) {
        try {
            mapper.update(null, new UpdateWrapper<User>().eq("id", id).set("pic", pic));
//            mapper.update(null, new UpdateWrapper<User>().eq("id", ids).set("pic", pic));
            return new ResultData(1, "头像更新成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResultData(-1, "头像更新失败");
        }

    }

    @Override
    public ResultData updatepass(String pass, String pass1, String pass2, HttpSession session) {
        User o=(User) session.getAttribute("user");
        pass=Md5Utils.md5(pass);
        if (!pass.equals(o.getPass()))return new ResultData(1,"原密码错误");
        if(!pass1.equals(pass2))return new ResultData(1,"新密码错误");
        pass1=Md5Utils.md5(pass1);
        o.setPass(pass1);
        mapper.update(null,new UpdateWrapper<User>().eq("id",o.getId()).set("pass",pass1));
        return new ResultData(1,"密码修改成功");
    }

    public ResultData updateAvatar(String ids, String pic) {
        try {
            mapper.update(null, new UpdateWrapper<User>().eq("id", ids).set("pic", pic));
            return new ResultData(1, "头像更新成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResultData(-1, "头像更新失败");
        }
    }




}