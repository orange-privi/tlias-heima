package com.itheima.mapper;

import com.github.pagehelper.Page;
import com.itheima.pojo.ClazzCount;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

/**
 * @author Mr.Li
 * @create 2024-04-23-10:45
 * 目标：
 */
@Mapper
public interface StudentsMapper {

    Page<Student> page(StudentQueryParam studentQueryParam);

    void add(Student student);

    @Select("select * from student where id=#{id}")
    Student getById(Integer id);

    void update(Student student);

    /**
     * 批量删除学生
     * @param ids
     */
    void delete(List<Integer> ids);

    @Update("update student set violation_count = violation_count+1,violation_score=violation_score+#{score} where id = #{id}")
    void violation(Integer id, Integer score);

    List<ClazzCount> count();

    List<Map> studentDegreeCount();
}
