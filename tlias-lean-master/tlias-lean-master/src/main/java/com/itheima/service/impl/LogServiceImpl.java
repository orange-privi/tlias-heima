package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.OperateLogMapper;
import com.itheima.pojo.OperateLog;
import com.itheima.pojo.PageBean;
import com.itheima.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Mr.Li
 * @create 2024-04-23-20:47
 * 目标：
 */
@Service
public class LogServiceImpl implements LogService {
    @Autowired
    private OperateLogMapper operateLogMapper;
    @Override
    public PageBean queryPage(Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        Page logPage = operateLogMapper.queryPage();
        return new PageBean(logPage.getTotal(),logPage.getResult());
    }
}
