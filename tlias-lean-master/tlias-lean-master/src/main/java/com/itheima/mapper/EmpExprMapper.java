package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-20-17:17
 * 目标：
 */
@Mapper
public interface EmpExprMapper {
    void insertBatch(List<EmpExpr> exprList);

    void deleteByEmpId(List<Integer> empIds);

    /**
     * 回显操作
     * @param id
     * @return
     */
    Emp getById(Integer id);
}
