package com.situ.service;

import com.situ.dto.ResultData;
import com.situ.pojo.User;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;

@Service
public interface User_service extends BaseService<User> {
    ResultData login(User u, HttpSession session);

    ResultData updatepass(String pass, String pass1, String pass2, HttpSession session);

    ResultData register(User u);

    ResultData updateAvatar(int ids, String pic);



}


