package com.itheima.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.Map;

/**
 * @author Mr.Li
 * @create 2024-04-23-17:13
 * 目标：
 */
@Slf4j
public class JWTUtils {
    private static String signKey = "SVRIRUlNQQ==";
    private static Long expire = 43200000L;

    /**
     * 生成JWT令牌
     *
     * @return 完善 EmpServiceImpl 中的 login 方法逻辑， 登录成功，生成JWT令牌并返回
     */
    public static String generateJwt(Map<String, Object> claims) {
        String token = Jwts.builder()
                .addClaims(claims)//设置载荷中的数据  即  令牌中的数据
                .signWith(SignatureAlgorithm.HS256, signKey)//设置编码格式以及 密钥
                .setExpiration(new Date(System.currentTimeMillis() + expire))//设置过期时间
                .compact();
        return token;
    }

    /**
     * 解析JWT令牌
     * @param jwt JWT令牌
     * @return JWT第二部分负载 payload 中存储的内容
     */
    public static Claims parseJWT(String jwt) {
        Claims claims = Jwts.parser()
                .setSigningKey(signKey)
                .parseClaimsJws(jwt)
                .getBody();
        return claims;
    }
}
