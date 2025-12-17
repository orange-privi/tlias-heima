package com.itheima;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Slf4j
public class LogTest {

//    public static final Logger log = LoggerFactory.getLogger(LogTest.class);//创建日志对象

    @Test
    public void testLog(){
        log.info("开始计算...");
        int sum = 0;
        try {
            int[] nums = {1, 5, 3, 2, 1, 4, 5, 4, 6, 7, 4, 34, 2, 23};
            for (int i = 0; i < nums.length; i++) {
                sum += nums[i];
            }
        } catch (Exception e) {
            log.info("程序运行出错...");
        }
        log.info("计算结果为: "+sum);
        log.info("结束计算...");
    }
    @Test
    public void testLogLevel(){
        log.trace("trace级别");
        log.debug("debug级别");
        log.info("info级别");
        log.warn("warn级别");
        log.error("error级别");
    }

}
