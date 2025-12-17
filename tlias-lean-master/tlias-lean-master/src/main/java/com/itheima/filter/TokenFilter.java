package com.itheima.filter;

import ch.qos.logback.core.status.Status;
import com.itheima.util.JWTUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.http.HttpStatus;
import org.springframework.util.StringUtils;

import java.io.IOException;

/**
 * @author Mr.Li
 * @create 2024-04-23-17:25
 * 目标：
 */

//@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        //1.获取请求url
        String url = request.getRequestURL().toString();

        //2.判断是不是登录请求 登录请求直接放行
        if (url.contains("/login")){
            chain.doFilter(request,response);
            return;
        }
        //3.获取token
        String token = request.getHeader("token");
        //4.判断token是否存在
        if (!StringUtils.hasLength(token)){
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return;
        }

        //5. 解析token，如果解析失败，返回错误结果（未登录）。
        try {
            JWTUtils.parseJWT(token);
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return;
        }

        //6.放行
        chain.doFilter(request,response);

    }
}
