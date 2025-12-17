package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.Dept;

import com.itheima.pojo.Result;
import com.itheima.service.DeptsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-13-15:48
 * 目标：
 */
@RestController
@RequestMapping("depts")
public class DeptsController {
//    @Resource(name = "deptsServiceImpl2")
    @Autowired
    private DeptsService deptsService;
    @RequestMapping
    public Result getAll() {
        List<Dept> depts = deptsService.list();
        return Result.success(depts);
    }

    @DeleteMapping
    @Log
    public Result delete(String id){
        deptsService.delete(id);
        return Result.success();
    }

    /**
     * 添加部门
     */
    @PostMapping
    @Log
    public Result add(@RequestBody Dept dept){
        deptsService.add(dept);
        return Result.success();
    }
    /**
     * 通过id查询
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        Dept dept = deptsService.getById(id);
        return Result.success(dept);
    }

    /**
     * 更新部门
     * @param dept
     * @return
     */
    @PutMapping
    @Log
    public Result update(@RequestBody Dept dept){
        deptsService.update(dept);
        return Result.success();
    }

//    @DeleteMapping("/{id}")
//    public Result delete(@PathVariable Integer id){
//        deptsService.delete();
//    }
}
