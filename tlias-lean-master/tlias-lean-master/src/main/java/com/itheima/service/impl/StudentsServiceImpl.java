package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.StudentsMapper;
import com.itheima.pojo.*;
import com.itheima.service.StudentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author Mr.Li
 * @create 2024-04-23-10:42
 * 目标：
 */
@Service
public class StudentsServiceImpl implements StudentsService {

    @Autowired
    private StudentsMapper studentsMapper;

    /**
     * 分页查询
     * @param studentQueryParam
     * @return
     */
    @Override
    public PageBean queryPage(StudentQueryParam studentQueryParam) {
        PageHelper.startPage(studentQueryParam.getPage(),studentQueryParam.getPageSize());
        Page<Student> page = studentsMapper.page(studentQueryParam);
        return new PageBean(page.getTotal(),page.getResult());
    }

    /**
     * 添加学生
     * @param student
     */
    @Override
    public void add(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        student.setCreateTime(LocalDateTime.now());
        studentsMapper.add(student);
    }

    @Override
    public Student getById(Integer id) {
        return studentsMapper.getById(id);
    }

    /**
     * 修改学生信息
     * @param student
     */
    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentsMapper.update(student);
    }

    @Override
    public void delete(List<Integer> ids) {
        studentsMapper.delete(ids);
    }

    @Override
    public void violation(Integer id, Integer score) {
        studentsMapper.violation(id,score);
    }
    @Override
    public ClazzCountOption count() {
        List<ClazzCount> clazzCounts = studentsMapper.count();

        List<String> clazzList = clazzCounts.stream().map(c -> c.getClazzName()).collect(Collectors.toList());
        List<Integer> countList = clazzCounts.stream().map(c -> c.getCount()).collect(Collectors.toList());

        return new ClazzCountOption(clazzList,countList);
    }
    /**
     * 统计学生学历人数
     * @return
     */
    @Override
    public List<Map> studentDegreeData() {
        return studentsMapper.studentDegreeCount();
    }
}
