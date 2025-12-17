package com.itheima.service;

import com.itheima.pojo.Dept;

import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-14-9:54
 * 目标：
 */
public interface DeptsService {
    /**
     * 分页查询
     * @return
     */
    List<Dept> list();
    /**
     * 通过id删除
     * @param id
     * @return
     */
    void delete(String id);
    /**
     * 添加部门
     * @return
     */
    void add(Dept dept);
    /**
     * 通过id查询
     * @param id
     * @return
     */
    Dept getById(Integer id);

    void update(Dept dept);
}
