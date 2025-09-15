package com.situ.pojo;

import lombok.Data;

@Data
public class Project {
    private Integer id;
    private String name;
    private String info;
    private Double price;
    private Integer count;
    private Integer status;
    private String item_ids;
    private String pic;
    private Integer isdel;
}
