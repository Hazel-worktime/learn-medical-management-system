package com.situ.serviceImpl;

import com.situ.mapper.Department_Mapper;
import com.situ.pojo.Department;
import com.situ.service.Department_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Department_serviceImpl extends BaseServiceImpl<Department> implements Department_service {

    @Autowired
    public Department_serviceImpl(Department_Mapper mapper) {
        super.setMapper(mapper);
    }
}

