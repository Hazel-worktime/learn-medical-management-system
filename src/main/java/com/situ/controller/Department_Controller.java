package com.situ.controller;

import com.situ.pojo.Department;
import com.situ.service.Department_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Department")
public class Department_Controller extends BaseController<Department> {

    @Autowired
    private Department_service departmentService;



    }

