package com.itheima;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.net.Socket;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Mr.Li
 * @create 2024-04-23-15:51
 * 目标：
 */
@SpringBootTest
public class JWTDemo {
    /**
     * 生成令牌
     */
    @Test
    public void testGenJwt(){
        Map<String,Object> claims = new HashMap<>();
        claims.put("id",10);
        claims.put("username","itheima");

        String jwt = Jwts.builder()
                .signWith(SignatureAlgorithm.HS256,"aXRjYXN0")//编码格式 以及编码密钥
                .addClaims(claims)//载荷  用来存储要jwt令牌中存储什么数据
                .setExpiration(new Date(System.currentTimeMillis()+10*60*1000))//设置令牌过期时间
                .compact();
        System.out.println(jwt);
    }

    /**
     * 解析jwt
     */
    @Test
    public void testParseJwt(){
        //注意：解析时如果密钥和生成jwt令牌时的密钥不同则会报错 解析失败
//        令牌被更改和过期 同样会被解析失败
        Claims claims = Jwts.parser().setSigningKey("aXRjYXN0")//设置密钥

                .parseClaimsJws("eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MTAsInVzZXJuYW1lIjoiaXRoZWltYSIsImV4cCI6MTcxMzg2NDEyNn0.J5Y0rYHBB12yxq3EwUyej0MzHiB5yH8aVZn_cxuJT6I")
                .getBody();
        System.out.println(claims);
    }

}
