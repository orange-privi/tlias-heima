package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.exception.ClazzsHasStudentsException;
import com.itheima.pojo.*;
import com.itheima.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-18-19:34
 * 目标：
 */
@RequestMapping("/clazzs")
@RestController
@Slf4j
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    /**
     * 分页查询
     * @param clazzQueryParam
     * @return
     */
    @GetMapping
    public Result queryPage( ClazzQueryParam clazzQueryParam){
        log.info("班级分页查询-参数-{}",clazzQueryParam);
        PageBean queryPage = clazzService.queryPage(clazzQueryParam);
        return Result.success(queryPage);
    }

    /**
     * 新增班级
     * @param clazz
     * @return
     */
    @Log
    @PostMapping
    public Result addClazz(@RequestBody Clazz clazz){
        log.info("添加用户信息：{}",clazz);
        clazzService.addClazz(clazz);
        return Result.success();
    }

    /**
     * 通过id查询班级信息 用于回显操作
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        Clazz clazz = clazzService.getById(id);
        return Result.success(clazz);
    }

    /**
     * 修改班级信息
     * @param clazz
     * @return
     */
    @Log
    @PutMapping
    public Result updateClazz(@RequestBody Clazz clazz){
        log.info("修改信息参数：{}",clazz);
        clazzService.updateClazz(clazz);
        return Result.success();
    }

    /**
     * 删除班级
     * @param id
     * @return
     */
    @Log
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        clazzService.delete(id);
        return Result.success();
    }

    /**
     * 查询所有班级
     * @return
     */
    @GetMapping("/list")
    public Result list(){
        List<Clazz> clazzList = clazzService.list();
        return Result.success(clazzList);
    }
}
