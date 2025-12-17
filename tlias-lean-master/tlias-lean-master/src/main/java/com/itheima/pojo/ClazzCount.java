package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Mr.Li
 * @create 2024-04-23-15:01
 * 目标：
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClazzCount {
    private String clazzName;
    private Integer count;
}
