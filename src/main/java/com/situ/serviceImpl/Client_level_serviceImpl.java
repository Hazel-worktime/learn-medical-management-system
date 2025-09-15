package com.situ.serviceImpl;

import com.situ.mapper.Client_level_Mapper;
import com.situ.pojo.Client_level;
import com.situ.service.Client_level_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Client_level_serviceImpl extends BaseServiceImpl<Client_level> implements Client_level_service {

    @Autowired
    public Client_level_serviceImpl(Client_level_Mapper mapper) {
        super.setMapper(mapper);
    }
}
