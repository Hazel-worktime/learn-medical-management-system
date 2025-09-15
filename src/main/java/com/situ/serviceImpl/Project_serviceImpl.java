package com.situ.serviceImpl;

import com.situ.mapper.Project_Mapper;
import com.situ.pojo.Project;
import com.situ.service.Project_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Project_serviceImpl extends BaseServiceImpl<Project> implements Project_service {

    @Autowired
    public Project_serviceImpl(Project_Mapper mapper) {
        super.setMapper(mapper);
    }
}

