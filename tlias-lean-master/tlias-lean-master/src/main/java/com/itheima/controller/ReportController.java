package com.itheima.controller;

import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.GenderCount;
import com.itheima.pojo.PosCount;
import com.itheima.pojo.Result;
import com.itheima.service.ClazzService;
import com.itheima.service.EmpService;
import com.itheima.service.StudentsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * @author Mr.Li
 * @create 2024-04-22-18:03
 * 目标：
 */
@RequestMapping("/report")
@RestController
@Slf4j
public class ReportController {

    @Autowired
    private EmpService empService;
    @Autowired
    private StudentsService studentsService;

    /**
     * 统计员工职位数量
     * @return
     */
    @GetMapping("/empJobData")
    public Result empJobDataCount(){
      log.info("统计职位人数");
      PosCount posCount = empService.jobCount();
      return Result.success(posCount);
    }

    /**
     * 统计员工性别
     * @return
     */
    @GetMapping("/empGenderData")
    public Result empGenderCount(){
        log.info("统计员工性别");
        List<GenderCount> map = empService.empGenderCount();
        return Result.success(map);
    }

    /**
     * 统计班级学生数量
     * @return
     */
    @GetMapping("/studentCountData")
    public Result studentCountData(){
        ClazzCountOption countOption = studentsService.count();
        return Result.success(countOption);
    }

    @GetMapping("/studentDegreeData")
    public Result studentDegreeData(){
       List<Map> maps = studentsService.studentDegreeData();
        return Result.success(maps);
    }
}
