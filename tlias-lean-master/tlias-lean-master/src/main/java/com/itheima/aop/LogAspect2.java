package com.itheima.aop;

import com.itheima.mapper.OperateLogMapper;
import com.itheima.pojo.OperateLog;
import com.itheima.util.JWTUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * @author Mr.Li
 * @create 2024-04-28-16:06
 * 目标：将操作日志存储到数据库
 */
@Aspect
@Component
@Slf4j
public class LogAspect2 {

    @Autowired
    private HttpServletRequest request;
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(com.itheima.anno.Log)")
    public Object recordLog(ProceedingJoinPoint pjp) throws Throwable {
        //1.获取操作人id    从token中获取id  和操作人姓名
        String token = request.getHeader("token");
        Claims claims = JWTUtils.parseJWT(token);
        Integer id = (Integer) claims.get("id");
        String username = (String) claims.get("username");
        //2.获取操作时间
        LocalDateTime now = LocalDateTime.now();
        //3.获取操作类名
        String clazzName = pjp.getTarget().getClass().toString();
        //4.获取操作方法名
        String methodName = pjp.getSignature().getName();
        //5.获取操作方法参数
        Object[] args = pjp.getArgs();
        //6.获取操作方法返回值
        long begin = System.currentTimeMillis();
        Object result = pjp.proceed();
        //7.获取操作耗时
        long end = System.currentTimeMillis();
        long costTime = end-begin;
        //封装成OperateLog类
        OperateLog operateLog = OperateLog.builder()
                .operateEmpId(id)
                .operateTime(now)
                .className(clazzName)
                .methodName(methodName)
                .methodParams(Arrays.toString(args))
                .returnValue(result.toString())
                .costTime(costTime)
                .operateEmpName(username)
                .build();

        //执行插入语句
        operateLogMapper.insert(operateLog);
        return result;
    }
}
