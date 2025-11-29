package com.coder.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        HttpSession session = req.getSession();
        String name = (String) session.getAttribute("name");
        String os = (String) session.getAttribute("os");
        String soft = (String) session.getAttribute("soft");
        String email = (String) session.getAttribute("email");
        out.println(name + "用户您好:<br>");
        out.println("您的操作系统是:" + os + "操作系统<br>");
        out.println("您的故障软件是:" + soft + "<br>");
        out.println("我们会在72小时内，将处理结果反馈到您的邮箱:" + email + ",请注意查收");
    }
}
