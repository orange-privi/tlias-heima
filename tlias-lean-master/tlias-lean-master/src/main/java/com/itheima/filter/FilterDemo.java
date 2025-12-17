package com.itheima.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;
import java.net.Socket;

/**
 * @author Mr.Li
 * @create 2024-04-27-10:38
 * 目标：
 */
//@WebFilter(urlPatterns = "/*")
//@WebFilter(urlPatterns = "/emps/*")
//@WebFilter(urlPatterns = "/login")
public class FilterDemo implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("过滤器初始化");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("过滤器拦截到了");
        System.out.println("过滤器----方法执行前");
        filterChain.doFilter(servletRequest,servletResponse);
        System.out.println("过滤器----方法执行后");
    }

    @Override
    public void destroy() {
        System.out.println("过滤器销毁了");
    }
}
