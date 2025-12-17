package com.itheima.mapper;

import com.github.pagehelper.Page;
import com.itheima.pojo.OperateLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface OperateLogMapper {

    //插入日志数据
    @Insert("insert into operate_log (operate_emp_id, operate_time, class_name, method_name, method_params, return_value, cost_time) " +
            "values (#{operateEmpId}, #{operateTime}, #{className}, #{methodName}, #{methodParams}, #{returnValue}, #{costTime});")
    public void insert(OperateLog log);

    @Select("select operate_log.id,operate_emp_id operateEmpId,operate_time,class_name,method_name,method_params,return_value," +
            "cost_time,name 'operateEmpName' from operate_log left join emp on emp.id = operate_emp_id order by operate_time desc")
    Page<OperateLog> queryPage();
}
