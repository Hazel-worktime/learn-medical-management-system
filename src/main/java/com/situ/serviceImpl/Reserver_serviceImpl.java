package com.situ.serviceImpl;

import com.situ.mapper.Reserver_Mapper;
import com.situ.pojo.Reserver;
import com.situ.service.Reserver_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Reserver_serviceImpl extends BaseServiceImpl<Reserver> implements Reserver_service {

    @Autowired
    public Reserver_serviceImpl(Reserver_Mapper mapper) {
        super.setMapper(mapper);
    }
}

