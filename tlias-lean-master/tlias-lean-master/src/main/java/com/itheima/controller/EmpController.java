package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.Emp;
import com.itheima.pojo.PageBean;
import com.itheima.pojo.QueryParams;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-20-10:41
 * 目标：
 */
@RequestMapping("/emps")
@RestController
@Slf4j
public class EmpController {
    @Autowired
    private EmpService empService;

    /**
     * 分页查询
     * @return
     */
//    @GetMapping
//    public Result page(@RequestParam(defaultValue = "1") Integer page,
//                       @RequestParam(defaultValue = "10") Integer pageSize){
//        //1.打印参数信息
//        log.info("请求参数：{},{}",page,pageSize);
//        //2.调用service
//        PageBean pageBean =  empService.page(page,pageSize);
//        //3.响应结果
//        return Result.success(pageBean);
//    }
    @GetMapping
    public Result page(QueryParams params){
        //1.打印参数信息
        log.info("请求参数：{}",params);
        //2.调用service
        PageBean pageBean =  empService.page(params);
        //3.响应结果
        return Result.success(pageBean);
    }

    /**
     * 添加员工
     * @param emp
     * @return
     * @throws Exception
     */
    @Log
    @PostMapping
    public Result add(@RequestBody Emp emp) throws Exception {
        log.info("添加员工的参数信息：{}",emp);
        empService.add(emp);
        return Result.success();
    }

    /**
     * 删除员工
     * @param ids
     * @return
     */
    @Log
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("要删除的员工id：{}",ids);

        empService.delete(ids);

        return Result.success();
    }

    /**
     * 通过id查询 用于修改回显操作
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        Emp emp = empService.getById(id);
        return Result.success(emp);
    }

    /**
     * 修改操作
     * @param emp
     * @return
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Emp emp){
        empService.update(emp);
        return Result.success();
    }

    /**
     * 查询所有用户
     * @return
     */
    @GetMapping("/list")
    public Result list(){
        List<Emp> emps = empService.list();
        return Result.success(emps);
    }
}
