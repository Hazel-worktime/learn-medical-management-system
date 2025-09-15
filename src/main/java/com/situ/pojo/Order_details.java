package com.situ.pojo;

import lombok.Data;

@Data
public class Order_details {
    private Integer id;
    private Integer main_id;
    private String date;
    private String info;
    private Integer item_id;
    private Integer status;
    private Integer user_id;
    private Integer isdel;
    private String comment;
}
