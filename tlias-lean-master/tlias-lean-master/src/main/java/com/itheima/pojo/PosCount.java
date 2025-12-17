package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * @author Mr.Li
 * @create 2024-04-22-18:06
 * 目标：
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PosCount {
    private List<String> jobList;
    private List<Integer> dataList;
}
