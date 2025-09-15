package com.situ.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("v_user")
public class User {
    public static String[] STATUSS={"在职","离职"};
    public static String[] POWERS={"管理员","操作员"};
    private Integer id;
    private String name;
    private Integer isdel;
    private Integer power;
    private Integer department_id;
    private Integer status;
    private String createdate;
    private String pass;
    private String department_name;
    private String pic;
    private String ids;

    public String getStatusname(){
        return STATUSS[status];
    }

    public String getPowername(){
        return POWERS[power];
    }
}
