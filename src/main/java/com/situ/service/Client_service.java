package com.situ.service;

import com.situ.dto.ResultData;
import com.situ.pojo.Client;

import javax.servlet.http.HttpSession;

public interface Client_service extends BaseService<Client> {

    ResultData login(Client client, HttpSession session);

    ResultData register(Client client);
}

