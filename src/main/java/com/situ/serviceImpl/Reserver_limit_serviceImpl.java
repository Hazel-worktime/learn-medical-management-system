package com.situ.serviceImpl;

import com.situ.mapper.Reserver_limit_Mapper;
import com.situ.pojo.Reserver_limit;
import com.situ.service.Reserver_limit_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Reserver_limit_serviceImpl extends BaseServiceImpl<Reserver_limit> implements Reserver_limit_service {

    @Autowired
    public Reserver_limit_serviceImpl(Reserver_limit_Mapper mapper) {
        super.setMapper(mapper);
    }
}



