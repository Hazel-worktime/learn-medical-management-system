package com.situ.serviceImpl;

import com.situ.mapper.Order_details_Mapper;
import com.situ.pojo.Order_details;
import com.situ.service.Order_details_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Order_details_serviceImpl extends BaseServiceImpl<Order_details> implements Order_details_service {

    @Autowired
    public Order_details_serviceImpl(Order_details_Mapper mapper) {
        super.setMapper(mapper);
    }
}


