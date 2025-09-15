package com.situ.serviceImpl;

import com.situ.mapper.Payinfo_Mapper;
import com.situ.pojo.Payinfo;
import com.situ.service.Payinfo_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Payinfo_serviceImpl extends BaseServiceImpl<Payinfo> implements Payinfo_service {

    @Autowired
    public Payinfo_serviceImpl(Payinfo_Mapper mapper) {
        super.setMapper(mapper);
    }
}


