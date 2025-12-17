package com.itheima.service;

import com.itheima.pojo.PageBean;

/**
 * @author Mr.Li
 * @create 2024-04-23-20:47
 * 目标：
 */
public interface LogService {
    PageBean queryPage(Integer page, Integer pageSize);
}
