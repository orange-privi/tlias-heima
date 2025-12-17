package com.itheima.filter;

import com.itheima.util.JWTUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.lang.Strings;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * @author Mr.Li
 * @create 2024-04-27-19:53
 * 目标：
 */
@WebFilter(urlPatterns = "/*")
public class LoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        //1.
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //1.获取请求路径
        String url = request.getRequestURL().toString();
        //2.判断是不是登录请求
        if (url != null && url.contains("login")) {
            //登录请求直接放行
            filterChain.doFilter(request, response);
            return;
        }
        //3.获取token
        String token = request.getHeader("token");
        System.out.println("token = " + token);
        //4.判断token是否存在
        if (StringUtils.isEmpty(token)) {
            //不存在  不放行
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        //5.解析token 查看token是否被修改  或者过时 以及正确性
        try {
            Claims claims = JWTUtils.parseJWT(token);
        } catch (Exception e) {
            //解析失败  token不正确
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        //6.登录成功放行
        filterChain.doFilter(request,response);


    }
}
