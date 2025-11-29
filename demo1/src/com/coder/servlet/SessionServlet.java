package com.coder.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Session")
public class SessionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();
        HttpSession session = req.getSession();
        out.println(session.getId());
        out.println("<br>");
        out.println(session.isNew() ? "New" : "Old");
        out.println("<br>");
        //Session失效
        //1.关闭浏览器
        //2.将工程从浏览器中退出
        //3.超过最大不活动时间 默认最大不活动时间 1800秒(30分钟)

        //设置最大不活动时间为5秒
        session.setMaxInactiveInterval(5);

        out.println("<a href='Session'>刷新</a>");
        out.println("<br>");
        out.println("<a href='Session?flag=in'>失效</a>");

        String flag = req.getParameter("flag");
        if (flag != null) {
            session.invalidate();
        }

    }
}
