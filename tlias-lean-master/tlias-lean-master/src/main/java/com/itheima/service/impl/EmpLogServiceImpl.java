package com.itheima.service.impl;

import com.itheima.mapper.EmpLogMapper;
import com.itheima.pojo.EmpLog;
import com.itheima.service.EmpLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author Mr.Li
 * @create 2024-04-21-12:09
 * 目标：
 */
@Service
public class EmpLogServiceImpl implements EmpLogService {
    @Autowired
    private EmpLogMapper empLogMapper;
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW )
    public void add(EmpLog empLog) {
        empLogMapper.insert(empLog);
    }
}
