package com.itheima.service.impl;

import com.itheima.mapper.DeptsMapper;
import com.itheima.pojo.Dept;
import com.itheima.service.DeptsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-14-9:54
 * 目标：
 */
@Service
public class DeptsServiceImpl2 implements DeptsService {
    @Autowired
    private DeptsMapper deptsMapper;


    @Override
    public List<Dept> list() {
        System.out.println("DeptsServiceImpl2=============执行了");

        return deptsMapper.list();
    }
    @Override
    public void delete(String id) {
        deptsMapper.delete(id);
    }

    @Override
    public void add(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptsMapper.add(dept);
    }

    /**
     * 通过id查询
     * @param id
     * @return
     */
    @Override
    public Dept getById(Integer id) {
        return deptsMapper.getById(id);
    }

    @Override

    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptsMapper.update(dept);
    }
}
