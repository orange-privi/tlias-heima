package com.itheima.mapper;

import com.itheima.pojo.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-23-10:06
 * 目标：
 */
@Mapper
public interface StudentMapper {
    @Select("select * from student where clazz_id=#{clazzId}")
    List<Student> getByClazzId(Integer clazzId);
}
