package com.situ.serviceImpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.situ.dto.ResultData;
import com.situ.mapper.Client_Mapper;
import com.situ.pojo.Client;
import com.situ.service.Client_service;
import com.situ.utils.DateUtils;
import com.situ.utils.Md5Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.util.List;

@Service
public class Client_serviceImpl extends BaseServiceImpl<Client> implements Client_service {

    @Autowired
    private Client_Mapper clientMapper;

    @Autowired
    public Client_serviceImpl(Client_Mapper mapper) {
        super.setMapper(mapper);
    }

    @Override
    public ResultData login(Client client, HttpSession session) {
        List<Client> list = clientMapper.selectList(
            new QueryWrapper<Client>().eq("isdel", 0).eq("nike", client.getNike())
        );

        if (list.size() != 1) {
            return new ResultData(-1, "客户不存在");
        }

        Client dbClient = list.get(0);

        String inputPass = Md5Utils.md5(client.getPass());
        if (!inputPass.equals(dbClient.getPass())) {
            return new ResultData(-2, "密码错误");
        }

        session.setMaxInactiveInterval(1800);
        session.setAttribute("client", dbClient);
        session.setAttribute("logintype", "client");

        return new ResultData(1);
    }

    @Override
    public ResultData register(Client client) {
        List<Client> existingClients = clientMapper.selectList(
                new QueryWrapper<Client>().eq("nike", client.getNike())
        );

        if (existingClients.size() > 0) {
            return new ResultData(-1, "客户昵称已存在");
        }

        client.setCreatedate(DateUtils.getNowtime());
        client.setPass(Md5Utils.md5(client.getPass()));
        client.setStatus(0);
        client.setPoint(0);
        client.setLevel_id(1);

        int result = clientMapper.insert(client);
        if (result > 0) {
            return new ResultData(1, "注册成功");
        } else {
            return new ResultData(-2, "注册失败");
        }
    }

    @Override
    public void update(Client client) {
        if (mapper == null) {
            throw new IllegalStateException("Mapper not initialized");
        }
        mapper.updateById(client);
    }
}
