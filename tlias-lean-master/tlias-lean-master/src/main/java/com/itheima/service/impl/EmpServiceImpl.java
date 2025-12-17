package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpLogService;
import com.itheima.service.EmpService;
import com.itheima.util.JWTUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author Mr.Li
 * @create 2024-04-20-10:46
 * 目标：
 */
@Service
@Slf4j

public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    @Autowired
    private EmpLogService empLogService;

    /**
     * 分页查询
     * @return
     */
//    @Override
//    public PageBean page(Integer page, Integer pageSize) {
//        //1.获取数据总数  total
//        Long total = empMapper.count();
//        //2.获取分页数据
//        pageSize = pageSize >= 0 ? pageSize : 5;
//        int index = (page - 1) * pageSize;
//        index = index >= 0 ? index : 0;
//        List<Emp> empList = empMapper.page(index, pageSize);
//        return new PageBean(total, empList);
//    }
    @Override
    public PageBean page(QueryParams params) {
        //1.获取数据总数  total
        PageHelper.startPage(params.getPage(),params.getPageSize());
        //2.获取分页数据
        Page<Emp> empList = empMapper.page(params);
        return new PageBean(empList.getTotal(), empList.getResult());
    }

    /**
     * 添加员工
     * @param emp
     * @throws Exception
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(Emp emp) throws Exception {
        try {
            //1.添加员工信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.add(emp);
            Integer id = emp.getId();
            //1.
//        int i = 1/0;
            //当抛出Exception异常时  事务的默认处理方式 将不在生效
//        需要通过设置 rollbackFor = Exception.class  事务才能生效
//            if (true) {
//                throw new Exception("测试异常");
//            }
            //2.添加员工工作经历信息
            List<EmpExpr> exprList = emp.getExprList();
            if (!CollectionUtils.isEmpty(exprList)){
                exprList.forEach(empExpr -> empExpr.setEmpId(id));
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), emp.toString());
            empLogService.add(empLog);
        }
    }
    /**
     * 删除用户
     * @param ids
     */
    @Override
    @Transactional
    public void delete(List<Integer> ids) {
        //删除用户
        empMapper.delete(ids);
        //删除用户工作经历
        empExprMapper.deleteByEmpId(ids);

    }
    /**
     * 回显操作
     * @param id
     * @return
     */
    @Override
    public Emp getById(Integer id) {
        return empExprMapper.getById(id);
    }

    /**
     * 修改操作
     * @param emp
     */
    @Override
    @Transactional
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
        //删除原来的员工经历信息
        empExprMapper.deleteByEmpId(Arrays.asList(emp.getId()));

//        添加员工经历
        List<EmpExpr> exprList = emp.getExprList();
        if (!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);
        }
    }

    /**
     * 统计员工职位人数
     * @return
     */
    @Override
    public PosCount jobCount() {
        List<PosCountPojo> posCounts = empMapper.jobCount();
        List<String> posList = posCounts.stream().map(e -> e.getPos()).collect(Collectors.toList());
        List<Integer> numList = posCounts.stream().map(e -> e.getNum()).collect(Collectors.toList());

        return new PosCount(posList,numList);
    }

    @Override
    public List<GenderCount> empGenderCount() {
        return empMapper.genderCount();
    }

    @Override
    public List<Emp> list() {
        return empMapper.list();
    }

    @Override
    public LoginInfo login(Emp emp) {
        Emp empLogin = empMapper.getUsernameAndPassword(emp);
        if (empLogin!=null){
            //登录成功  生成 jwt
            Map<String,Object> map = new HashMap();
            map.put("id",empLogin.getId());
            map.put("username",empLogin.getUsername());

            String jwt = JWTUtils.generateJwt(map);

            LoginInfo loginInfo = new LoginInfo(empLogin.getId(),emp.getUsername(),emp.getName(),jwt);
            return loginInfo;
        }
        return null;
    }


}
