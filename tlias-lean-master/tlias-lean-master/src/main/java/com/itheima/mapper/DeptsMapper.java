package com.itheima.mapper;

import com.itheima.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-17-10:23
 * 目标：
 */
@Mapper
public interface DeptsMapper {

    @Select("select * from dept")
    List<Dept> list();


    @Delete("delete from  dept where id=#{id}")
    void delete(String id);
    @Insert("insert into dept(name,create_time,update_time)" +
            "values (#{name},#{createTime},#{updateTime})")
    void add(Dept dept);

    @Select("select * from dept where id = #{id}")
    Dept getById(Integer id);

//    @Update("update dept set name=#{name} ,update_time=#{updateTime} where id=#{id} ")
    void update(Dept dept);
}
