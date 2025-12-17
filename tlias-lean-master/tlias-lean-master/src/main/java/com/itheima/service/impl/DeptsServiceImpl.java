package com.itheima.service.impl;

import com.itheima.pojo.Dept;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-14-9:54
 * 目标：
 */
//@Service
public class DeptsServiceImpl  {
//    @Autowired
//    private DeptsDao deptsDao;


//    @Override
    public List<Dept> list() {
        System.out.println("DeptsServiceImpl1=============执行了");
//        List<String> lines = deptsDao.list();
        List<Dept> depts = new ArrayList<>();
//        for (String line : lines) {
//            String[] split = line.split(",");
//            LocalDateTime updateTime = LocalDateTime.parse(split[2], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
//            depts.add(new Dept(Integer.parseInt(split[0]), split[1], updateTime,LocalDateTime.now()));
//        }
        return depts;
    }

//    @Override
    public void delete(String id) {

    }

//    @Override
    public void add(Dept dept) {

    }
}
