package com.situ.pojo;

import lombok.Data;

@Data
public class Reserver_limit {
    private Integer id;
    private String date;
    private String time;
    private Integer allcount;
    private Integer count;
    private Integer status;
    private Integer isdel;

    public Reserver_limit() {}

    public Reserver_limit(Integer id, String date, String time, Integer allcount, Integer count, Integer status, Integer isdel) {
        this.id = id;
        this.date = date;
        this.time = time;
        this.allcount = allcount;
        this.count = count;
        this.status = status;
        this.isdel = isdel;
    }


    @Override
    public String toString() {
        return "Reserver_limit{" +
                "id=" + id +
                ", date='" + date + '\'' +
                ", time='" + time + '\'' +
                ", allcount=" + allcount +
                ", count=" + count +
                ", status=" + status +
                ", isdel=" + isdel +
                '}';
    }
}


