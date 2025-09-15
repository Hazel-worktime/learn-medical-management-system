package com.situ.config;

import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginIntercepor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        System.out.println("Request URI: " + request.getRequestURI());
        String url = request.getRequestURI();
        Object loginType = request.getSession().getAttribute("logintype");
        Object client = request.getSession().getAttribute("client");
        Object user = request.getSession().getAttribute("user");


        if (url.equals("/login.html") || url.equals("/loginapp.html") ||
                url.startsWith("/User/login") || url.startsWith("/Client/login") ||
                url.startsWith("/Client/register") || url.startsWith("/js/") ||
                url.startsWith("/layui/") || url.startsWith("/uploads/") ||
                url.startsWith("/Card/")) {
            return true;
        }

        if (url.startsWith("/app/") || url.equals("/indexApp.html")) {
            if (client != null) {
                return true;
            } else {
                response.sendRedirect("/loginapp.html");
                return false;
            }
        }
        else {
            if (user != null) {
                return true; // 用户已登录
            } else {
                // 未登录，重定向
                response.sendRedirect("/login.html");
                return false;
            }
        }
    }
}