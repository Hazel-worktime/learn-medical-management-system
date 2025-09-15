package com.situ.controller;

import com.situ.pojo.Project;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Project")
public class Project_Controller extends BaseController<Project> {
}
