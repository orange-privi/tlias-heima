package com.itheima.handle;

import com.itheima.exception.BaseException;
import com.itheima.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author Mr.Li
 * @create 2024-04-22-16:57
 * 目标：
 */
@RestControllerAdvice //@ControllerAdvice @ResponseBody
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BaseException.class)
    public Result handlerException(BaseException e){
        log.info("异常信息：{}",e.getMessage());
        return Result.error(e.getMessage());
    }
    @ExceptionHandler
    public Result Exception(Exception e){
        log.info("异常信息：{}",e.getMessage());
        return Result.error("对不起，服务器异常，请等会重试");
    }
}
