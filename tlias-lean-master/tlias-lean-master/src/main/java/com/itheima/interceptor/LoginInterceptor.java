package com.itheima.interceptor;

import com.aliyuncs.utils.StringUtils;
import com.itheima.util.JWTUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.plugin.Interceptor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * @author Mr.Li
 * @create 2024-04-27-16:44
 * 目标：
 */
@Component
@Slf4j
public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //1.获取请求头中的token
        String token = request.getHeader("token");
        //2.判断token是否存在
        if (StringUtils.isEmpty(token)){
            log.info("token不存在");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        //3.解析token 判断token是否正确 有没有过期或者被更改
        try {
            JWTUtils.parseJWT(token);
        } catch (Exception e) {
            // token解析失败
            log.info("token解析失败");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        return true;

    }
}
