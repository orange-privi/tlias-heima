package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.*;
import com.itheima.service.StudentsService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-23-10:35
 * 目标：
 */
@RestController
@Slf4j
@RequestMapping("/students")
public class StudentsController {
    @Autowired
    private StudentsService studentsService;

    /**
     * 分页查询
     * @param studentQueryParam
     * @return
     */
    @GetMapping
    public Result queryPage(StudentQueryParam studentQueryParam){
        PageBean pageBean = studentsService.queryPage(studentQueryParam);
        return Result.success(pageBean);
    }

    /**
     * 添加学生
     * @param student
     * @return
     */
    @Log
    @PostMapping
    public Result add(@RequestBody Student student){
        studentsService.add(student);
        return Result.success();
    }
    /**
     * 通过id查询
     * @return
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        Student student = studentsService.getById(id);
        return Result.success(student);
    }

    /**
     * 修改学生信息
     * @param student
     * @return
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Student student){
        studentsService.update(student);
        return Result.success();
    }

    /**
     * 删除学生
     * @param ids
     * @return
     */
    @Log
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids){
        log.info("要删除的学生id：{}",ids);
        studentsService.delete(ids);
        return Result.success();
    }

    @PutMapping("violation")
    // public Result violation(@PathVariable Integer id,@PathVariable Integer score){
    public Result violation(@RequestBody ViolationParam violationParam){
        log.info("要处理的学生id：{}，要处理的违纪分数：{}",violationParam.getId(),violationParam.getDisciplineScore());
        if (violationParam.getId() == null || violationParam.getDisciplineScore() == null){

            return Result.error("参数错误");
        }
        Integer id = violationParam.getId();
        Integer disciplineScore = violationParam.getDisciplineScore();
        studentsService.violation(id,disciplineScore);
        return Result.success();
    }
}
