package com.itheima.mapper;

import com.github.pagehelper.Page;
import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzCount;
import com.itheima.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-18-19:51
 * 目标：
 */
@Mapper
public interface ClazzMapper {
    /**
     * 分页查询
     * @param clazzQueryParam
     * @return
     */
    Page<Clazz> queryPage(ClazzQueryParam clazzQueryParam);

    /**
     * 添加班级
     * @param clazz
     */
    void addClazz(Clazz clazz);

    /**
     * 查询班级
     * @param id
     * @return
     */
    @Select("select * from clazz where id=#{id}")
    Clazz getById(Integer id);

    /**
     * 修改
     * @param clazz
     */
    void update(Clazz clazz);

    @Delete("delete from clazz where id = #{id}")
    void delete(Integer id);

    @Select("select * from clazz")
    List<Clazz> list();

}
