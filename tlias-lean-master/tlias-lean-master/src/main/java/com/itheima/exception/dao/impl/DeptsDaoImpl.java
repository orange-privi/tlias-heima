package com.itheima.exception.dao.impl;

import com.itheima.exception.dao.DeptsDao;
import org.apache.commons.io.IOUtils;

import java.io.InputStream;
import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-14-9:55
 * 目标：
 */
//@Repository
public class DeptsDaoImpl implements DeptsDao {
    @Override
    public List<String> list() {
        //        1.获取类加载器
        ClassLoader classLoader = this.getClass().getClassLoader();
//        2.将要加载的文件加载到内存中并返回流
        InputStream resource = classLoader.getResourceAsStream("dept.txt");
        //3.读取文件内容
        List<String> lines = IOUtils.readLines(resource, "utf-8");
        return lines;
    }
}
