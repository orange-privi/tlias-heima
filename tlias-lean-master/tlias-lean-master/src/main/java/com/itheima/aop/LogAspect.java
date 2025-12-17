package com.itheima.aop;

import com.itheima.mapper.OperateLogMapper;
import com.itheima.pojo.OperateLog;
import com.itheima.util.JWTUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @author Mr.Li
 * @create 2024-04-23-19:59
 * 目标：
 */
//@Component
//@Aspect
public class LogAspect {
    @Autowired
    private HttpServletRequest request;
    @Autowired
    private OperateLogMapper logMapper;

    @Around("@annotation(com.itheima.anno.Log)")
    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {
        String token = request.getHeader("token");
        Claims claims = JWTUtils.parseJWT(token);
        Integer id = (Integer) claims.get("id");
        String name = (String) claims.get("username");

        LocalDateTime localDateTime = LocalDateTime.now();

        String className = joinPoint.getTarget().getClass().toString();
        String methodName = joinPoint.getSignature().getName();
        String args = joinPoint.getArgs().toString();
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        String returnValue = result.toString();
        Long costTime = end - start;

        OperateLog operateLog = new OperateLog(null,id,localDateTime,className,methodName,args,returnValue,costTime,name);
        logMapper.insert(operateLog);

        return result;
    }
}
