package com.situ.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.situ.dto.ResultData;
import com.situ.dto.ResultInfo;
import com.situ.dto.SearchInfo;
import com.situ.service.BaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;


public abstract class BaseController<T> {

    @Autowired
    protected BaseService<T> myservice;

    private BaseService<T> getService() {
        return myservice;
    }

    private  Class<T> getTClass(){
        Class<?> subclass = this.getClass();
        Type genericSuperclass = subclass.getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType pt = (ParameterizedType) genericSuperclass;
            return (Class<T>) pt.getActualTypeArguments()[0];
        }
        return null;
    }
    @RequestMapping("getArray")
    public String[]   getArray(String name) throws Exception {
        Class<T> cls=getTClass();
       Field f= cls.getField(name);
       return (String[])f.get(null);
    }
    @RequestMapping("getAll")
    public List<T> getAll() throws  Exception{
        SearchInfo info=new SearchInfo();
        info.setLimit(100000l);
        QueryWrapper<T> q=new QueryWrapper<>();
        Class cls=getTClass();
        try {
            cls.getDeclaredField("isdel");
            q.eq("isdel",0);
        }catch (Exception e){

        }
        ResultInfo result= getService().select(info,q);
        return result.getData();
    }


    @RequestMapping("select")
public ResultInfo select(SearchInfo sea, String where) throws Exception {
    QueryWrapper<T> ex = null;
    System.out.println("Received where condition: " + where); // 添加调试日志

    if (where != null && !where.isEmpty()) {
        ex = new QueryWrapper<>();
        String[] conditions = where.split(" and ");
        for (String condition : conditions) {
            if (condition.contains(" like ")) {
                String[] parts = condition.split(" like ");
                String field = parts[0].trim();
                String value = parts[1].trim().replace("'", "").replace("%", "");
                ex.like(field, value);
            } else if (condition.contains(" in ")) {
                String[] parts = condition.split(" in ");
                String field = parts[0].trim();
                String valuesStr = parts[1].trim().replace("(", "").replace(")", "");
                String[] values = valuesStr.split(",");
                List<Integer> intValues = new ArrayList<>();
                for (String val : values) {
                    try {
                        intValues.add(Integer.parseInt(val.trim()));
                    } catch (NumberFormatException e) {
                        System.err.println("Invalid number format: " + val);
                    }
                }
                if (!intValues.isEmpty()) {
                    ex.in(field, intValues);
                }
            } else if (condition.contains("=")) {
                String[] parts = condition.split("=");
                String field = parts[0].trim();
                String value = parts[1].trim().replace("'", "");
                try {
                    Integer intValue = Integer.parseInt(value);
                    ex.eq(field, intValue);
                } catch (NumberFormatException e) {
                    ex.eq(field, value);
                }
            }
        }
    }
    ResultInfo result = getService().select(sea, ex);
    System.out.println("Query result count: " + (result.getData() != null ? result.getData().size() : 0));
    return result;
}




    @RequestMapping("insert")
    public ResultData insert(T t)throws Exception{
        System.out.println("Inserting object: " + t);
    getService().insert(t);
    return new ResultData(1);
}

@RequestMapping("update")
public ResultData update(T t)throws Exception{
    System.out.println("Updating object: " + t);
    getService().update(t);
    return new ResultData(1);
}

@RequestMapping("delete")
public ResultData delete(int id)throws Exception{
    System.out.println("Deleting object with id: " + id);
    getService().delete(id);
    return new ResultData(1);
}

    @RequestMapping("get")
    public T get(int id)throws Exception{
       return getService().getById(id);
    }

}
