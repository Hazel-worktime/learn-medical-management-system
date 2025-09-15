package com.situ.controller;

import com.situ.dto.ResultData;
import com.situ.pojo.Client;
import com.situ.service.Client_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/Client")
public class ClientController extends BaseController<Client> {

    @Autowired
    private Client_service clientService;

    @PostMapping("login")
    public ResultData login(Client client, HttpSession session) {
        return clientService.login(client, session);
    }

    @PostMapping("register")
    public ResultData register(Client client) {
        return clientService.register(client);
    }

    @PostMapping("update")
    public ResultData updateClient(Client client) {
        try {
            System.out.println("Updating client: " + client);
            myservice.update(client);
            return new ResultData(1);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResultData(-1, "更新失败: " + e.getMessage());
        }
    }

    @RequestMapping("self")
    public Object self(HttpSession session) throws Exception {
        return session.getAttribute("client");
    }

    @RequestMapping("outlogin")
    public void outlogin(HttpSession session, HttpServletResponse resp) throws Exception {
        session.removeAttribute("client");
        session.removeAttribute("logintype");
        resp.sendRedirect("/loginapp.html");
    }
}
