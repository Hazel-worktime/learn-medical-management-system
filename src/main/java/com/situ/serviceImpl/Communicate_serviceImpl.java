package com.situ.serviceImpl;

import com.situ.mapper.Communicate_Mapper;
import com.situ.pojo.Communicate;
import com.situ.service.Communicate_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Communicate_serviceImpl extends BaseServiceImpl<Communicate> implements Communicate_service {

    @Autowired
    public Communicate_serviceImpl(Communicate_Mapper mapper) {
        super.setMapper(mapper);
    }
}


