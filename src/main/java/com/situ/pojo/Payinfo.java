package com.situ.pojo;

import lombok.Data;

@Data
public class Payinfo {
    private Integer id;
    private String date;
    private Integer client_id;
    private Integer project_id;
    private Double price;
    private Integer paystatus;
    private Integer isdel;
}
