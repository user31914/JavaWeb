//package com.coder.util;
//
//import com.coder.entity.Admin;
//
//import javax.servlet.*;
//import javax.servlet.annotation.WebFilter;
//import javax.servlet.annotation.WebInitParam;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//import java.io.IOException;
//
//@WebFilter(value = "/*", initParams = {@WebInitParam(name = "path", value = "login_ajax.jsp"),
//        @WebInitParam(name = "allow", value = "login,res,.css,index.jsp")})
//public class PermissionFilter implements Filter {
//    private String path;
//    private String allow;
//
//    @Override
//    public void init(FilterConfig filterConfig) throws ServletException {
//        path = filterConfig.getInitParameter("path");
//        allow = filterConfig.getInitParameter("allow");
//    }
//
//    @Override
//    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
//        HttpServletRequest request = (HttpServletRequest) servletRequest;
//        HttpServletResponse response = (HttpServletResponse) servletResponse;
//        HttpSession session = request.getSession();
//        //获取用户访问地址
//        String requestURI = request.getRequestURI();
//        String queryString = request.getQueryString();
//        requestURI = (queryString == null ? requestURI : requestURI + "?" + queryString);
//        System.out.println(requestURI);
//        String[] allows = allow.split(",");
//        for (String allow : allows) {
//            if (requestURI.contains(allow)) {
//                System.out.println(allow + "被放过去了");
//                filterChain.doFilter(servletRequest, servletResponse);
//                return;
//            }
//        }
//        Admin admin = (Admin) session.getAttribute("admin");
//        if (admin == null) {
//            response.sendRedirect(path);
//        } else {
//            //如果已经登录过，直接放行
//            filterChain.doFilter(servletRequest, servletResponse);
//        }
//    }
//}
