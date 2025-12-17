package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.exception.ClazzsHasStudentsException;
import com.itheima.mapper.ClazzMapper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.*;
import com.itheima.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Mr.Li
 * @create 2024-04-18-19:45
 * 目标：
 */
@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public PageBean queryPage(ClazzQueryParam clazzQueryParam) {
        PageHelper.startPage(clazzQueryParam.getPage(),clazzQueryParam.getPageSize());
        Page<Clazz> page = clazzMapper.queryPage(clazzQueryParam);
        LocalDate now = LocalDate.now();
        page.forEach(clazz -> {
            if (now.compareTo(clazz.getBeginDate())<0){
                clazz.setStatus("未开班");
            }else if (now.compareTo(clazz.getEndDate())>0){
                clazz.setStatus("已结课");
            }else {
                clazz.setStatus("已开班");
            }
        });
        return new PageBean(page.getTotal(),page.getResult());
    }

    /**
     * 新增班级
     * @param clazz
     */
    @Override
    public void addClazz(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazz.setCreateTime(LocalDateTime.now());

        clazzMapper.addClazz(clazz);
    }

    /**
     * 通过id查询班级信息
     * @param id
     * @return
     */
    @Override
    public Clazz getById(Integer id) {
        return clazzMapper.getById(id);
    }

    /**
     * 修改班级信息
     * @param clazz
     */
    @Override
    public void updateClazz(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
    }

    /**
     * 删除班级
     * @param id
     */
    @Override
    public void delete(Integer id)  {
        List<Student> students = studentMapper.getByClazzId(id);
        if (students!=null && students.size()!=0){
            throw new ClazzsHasStudentsException("对不起，该班级下有学生，不能直接删除");
        }
        clazzMapper.delete(id);
    }

    /**
     * 查询所有班级信息
     * @return
     */
    @Override
    public List<Clazz> list() {

        return clazzMapper.list();
    }



}
