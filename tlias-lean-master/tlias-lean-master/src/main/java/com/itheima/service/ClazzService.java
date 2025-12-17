package com.itheima.service;

import com.itheima.exception.ClazzsHasStudentsException;
import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageBean;

import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-18-19:45
 * 目标：
 */
public interface ClazzService {
    PageBean queryPage(ClazzQueryParam clazzQueryParam);

    /**
     * 添加班级
     * @param clazz
     */
    void addClazz(Clazz clazz);

    /**
     * 通过id查询班级信息
     * @param id
     * @return
     */
    Clazz getById(Integer id);

    /**
     * 修改班级信息
     * @param clazz
     */
    void updateClazz(Clazz clazz);

    /**
     * 删除班级
     */
    void delete(Integer id) throws ClazzsHasStudentsException;

    /**
     * 查询所有班级信息
     * @return
     */
    List<Clazz> list();


}
