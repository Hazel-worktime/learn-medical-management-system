package com.situ.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("v_reserver")
public class Reserver {
    private Integer id;
    private String date;
    private String todate;
    private String totime;
    private Integer client_id;
    private Integer project_id;
    private Integer status;
    private Integer isdel;

    private String client_name;
    private String project_name;

    public Reserver() {}

    public Reserver(Integer id, String date, String todate, String totime, Integer client_id, Integer project_id, Integer status, Integer isdel) {
        this.id = id;
        this.date = date;
        this.todate = todate;
        this.totime = totime;
        this.client_id = client_id;
        this.project_id = project_id;
        this.status = status;
        this.isdel = isdel;
    }
    @Override
    public String toString() {
        return "Reserver{" +
                "id=" + id +
                ", date='" + date + '\'' +
                ", todate='" + todate + '\'' +
                ", totime='" + totime + '\'' +
                ", client_id=" + client_id +
                ", project_id=" + project_id +
                ", status=" + status +
                ", isdel=" + isdel +
                '}';
    }
}
