package com.situ.serviceImpl;

import com.situ.mapper.Project_item_Mapper;
import com.situ.pojo.Project_item;
import com.situ.service.Project_item_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Project_item_serviceImpl extends BaseServiceImpl<Project_item> implements Project_item_service {

    @Autowired
    public Project_item_serviceImpl(Project_item_Mapper mapper) {
        super.setMapper(mapper);
    }
}


