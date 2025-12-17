package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * @author Mr.Li
 * @create 2024-04-18-19:37
 * 目标：
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClazzQueryParam {
    private String name;
    private Integer page;
    private Integer pageSize;
    @DateTimeFormat(pattern = "YYYY-MM-dd")
    private LocalDate begin;

    @DateTimeFormat(pattern = "YYYY-MM-dd")
    private LocalDate end;
}
