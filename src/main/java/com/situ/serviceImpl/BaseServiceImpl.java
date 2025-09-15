package com.situ.serviceImpl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.situ.dto.ResultInfo;
import com.situ.dto.SearchInfo;
import com.situ.service.BaseService;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

public class BaseServiceImpl<T> implements BaseService<T> {
    protected BaseMapper<T> mapper;

    protected void setMapper(BaseMapper<T> mapper) {
        this.mapper = mapper;
    }

    @SuppressWarnings("unchecked")
    private Class<T> getTClass() {
        Class<?> subclass = this.getClass();
        Type genericSuperclass = subclass.getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType pt = (ParameterizedType) genericSuperclass;
            return (Class<T>) pt.getActualTypeArguments()[0];
        }
        return null;
    }

    @Override
    public ResultInfo select(SearchInfo sea, QueryWrapper<T> ex) {
        if (mapper == null) {
            throw new IllegalStateException("Mapper not initialized");
        }

        ResultInfo info = new ResultInfo();
        QueryWrapper<T> q = sea.getQuery(ex, getTClass());
        Class<?> cls = getTClass();

        try {
            cls.getDeclaredField("isdel");
            q.eq("isdel", 0);
        } catch (Exception e) {
        }

        if (sea.getLimit() < 10000) {
            IPage<T> po = sea.getPageInfo(getTClass());
            po = mapper.selectPage(po, q);
            info.setData(po.getRecords());
            info.setCount(po.getTotal());
        } else {
            info.setData(mapper.selectList(q));
        }
        info.setParams(sea.getSea_val());
        return info;
    }

    @Override
    public List<T> SelectList(Wrapper<T> q) {
        if (mapper == null) {
            throw new IllegalStateException("Mapper not initialized");
        }
        return mapper.selectList(q);
    }

    @Override
    public void insert(T u) {
        if (mapper == null) {
            throw new IllegalStateException("Mapper not initialized");
        }
        mapper.insert(u);
    }

    @Override
    public void update(T u) {
        if (mapper == null) {
            throw new IllegalStateException("Mapper not initialized");
        }
        mapper.updateById(u);
    }

    @Override
    public void delete(int id) {
        if (mapper == null) {
            throw new IllegalStateException("Mapper not initialized");
        }

        Class<?> cls = getTClass();
        try {
            cls.getDeclaredField("isdel");
            mapper.update(null, new UpdateWrapper<T>().eq("id", id).set("isdel", "1"));
        } catch (Exception e) {
            mapper.deleteById(id);
        }
    }

    @Override
    public T getById(int id) {
        if (mapper == null) {
            throw new IllegalStateException("Mapper not initialized");
        }
        return mapper.selectById(id);
    }
}