package com.situ.serviceImpl;

import com.situ.mapper.Order_main_Mapper;
import com.situ.pojo.Order_main;
import com.situ.service.Order_main_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Order_main_serviceImpl extends BaseServiceImpl<Order_main> implements Order_main_service {

    @Autowired
    public Order_main_serviceImpl(Order_main_Mapper mapper) {
        super.setMapper(mapper);
    }
}

