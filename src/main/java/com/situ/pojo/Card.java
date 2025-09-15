package com.situ.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("card")
public class Card {
    public static String[] STATUSES = {"未使用", "已使用", "已过期", "已作废"};
    private Integer id;
    private String code;
    private Integer count;
    private Integer tocount;
    private Integer project_id;
    private String createdate;
    private Integer client_id;
    private Integer status;
    private Double price;
    private Integer user_id;
    private Integer isdel;
    private Integer payinfo_id;
    private Integer complte;

    public String getStatusName() {
        if (status != null && status >= 0 && status < STATUSES.length) {
            return STATUSES[status];
        }
        return "未知状态";
    }
}
