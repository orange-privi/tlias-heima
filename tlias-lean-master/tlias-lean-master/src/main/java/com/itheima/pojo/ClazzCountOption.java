package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-14-8:36
 * 目标：
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClazzCountOption {
    private List clazzList;
    private List dataList;
}
