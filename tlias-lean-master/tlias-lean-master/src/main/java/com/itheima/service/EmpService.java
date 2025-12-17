package com.itheima.service;

import com.itheima.pojo.*;

import java.util.List;
import java.util.Map;

/**
 * @author Mr.Li
 * @create 2024-04-20-10:46
 * 目标：
 */
public interface EmpService {
    /**
     * 分页查询

     * @return
     */
    PageBean page(QueryParams params);

    void add(Emp emp) throws Exception;

    /**
     * 删除用户
     * @param ids
     */
    void delete(List<Integer> ids);

    /**
     * 查询用户信息，回显操作
     * @param id
     * @return
     */
    Emp getById(Integer id);

    void update(Emp emp);

    /**
     * 统计员工职位人数信息
     * @return
     */
    PosCount jobCount();

    /**
     * 统计员工性别
     * @return
     */
    List<GenderCount> empGenderCount();

    /**
     * 查询所有用户
     * @return
     */
    List<Emp> list();

    /**
     * 登录
     * @param emp
     * @return
     */
    LoginInfo login(Emp emp);
}
