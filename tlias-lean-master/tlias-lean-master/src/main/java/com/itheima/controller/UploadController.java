package com.itheima.controller;

import com.itheima.config.AliyunOSSProperties;
import com.itheima.pojo.Result;
import com.itheima.util.AliyunOSSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

/**
 * @author Mr.Li
 * @create 2024-04-21-8:38
 * 目标：
 */
@RestController
@Slf4j
public class UploadController {

    @Autowired
    private AliyunOSSProperties aliyunOSSProperties;
    /**
     * 文件上传
     * @param file
     * @return
     * @throws IOException
     */
//    @PostMapping("/upload")
//    public Result upload(String username, String age, MultipartFile file) throws IOException {
//        log.info("参数为：{},{},{}",username,age,file);
//        //获取文件名
//        String filename = file.getOriginalFilename();
//        //获取文件后缀
//        String endName = filename.substring(filename.lastIndexOf("."));
//        //使用UUID生成文件名
//        String name = UUID.randomUUID().toString();
//
//        String newFileName = name+endName;
//        //将文件下载到本地中
//        file.transferTo(new File("D:/learn/file/"+newFileName));
//        return Result.success();
//    }
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("参数为：{}",file);
        //获取文件名
        String filename = file.getOriginalFilename();
        //获取文件后缀
        String extName = filename.substring(filename.lastIndexOf("."));
        String url = AliyunOSSUtils.upload(aliyunOSSProperties.getEndpoint(),aliyunOSSProperties.getBucketName(),file.getBytes(),extName);
        return Result.success(url);
    }
}
