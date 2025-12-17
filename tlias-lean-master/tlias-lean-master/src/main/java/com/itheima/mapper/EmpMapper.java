package com.itheima.mapper;

import com.github.pagehelper.Page;
import com.itheima.pojo.Emp;
import com.itheima.pojo.GenderCount;
import com.itheima.pojo.PosCountPojo;
import com.itheima.pojo.QueryParams;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

/**
 * @author Mr.Li
 * @create 2024-04-20-10:52
 * 目标：
 */
@Mapper
public interface EmpMapper {
//    @Select("select count(*) from emp left join dept on emp.dept_id = dept.id")
//    Long count();

//    @Select("select emp.*,dept.name deptName from emp left join dept on emp.dept_id = dept.id limit #{index},#{pageSize}")
//    List<Emp> page(int index, Integer pageSize);
    Page<Emp> page(QueryParams params);

    int add( Emp emp);

    void delete(List<Integer> ids);

    void update(Emp emp);

    List<PosCountPojo> jobCount();

    /**
     * 统计员工性别
     * @return
     */
    List<GenderCount> genderCount();

    @Select("select * from emp")
    List<Emp> list();

    /**
     * 登录
     * @param emp
     * @return
     */
    Emp getUsernameAndPassword(Emp emp);
}
