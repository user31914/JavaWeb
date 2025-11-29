package com.coder.servlet;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ApiServlet")
public class ApiServlet extends HttpServlet {
    public ApiServlet() {
        System.out.println("servlet的构造方法");
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        System.out.println("servlet的初始化方法");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("处理用户请求");
    }

    @Override
    public void destroy() {
        System.out.println("销毁处理方法");
    }
}
