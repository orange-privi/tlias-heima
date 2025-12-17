package com.itheima.service;

import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.PageBean;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;

import java.util.List;
import java.util.Map;

/**
 * @author Mr.Li
 * @create 2024-04-23-10:42
 * 目标：
 */
public interface StudentsService {
    /**
     * 学生分页查询
     * @param studentQueryParam
     * @return
     */
    PageBean queryPage(StudentQueryParam studentQueryParam);

    /**
     * 添加学生
     * @param student
     */
    void add(Student student);

    /**
     * 通过id查询
     * @param id
     * @return
     */
    Student getById(Integer id);

    /**
     * 修改学生信息
     * @param student
     */
    void update(Student student);

    /**
     * 删除学生
     * @param ids
     */
    void delete(List<Integer> ids);

    /**
     * 违纪
     * @param id
     * @param score
     */
    void violation(Integer id, Integer score);

    /**
     * 查询班级学生数量
     * @return
     */
    ClazzCountOption count();

    /**
     * 统计学生学历人数
     * @return
     */
    List<Map> studentDegreeData();
}
