package com.coder.servlet;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/ContextServlet")
public class ContextServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("req", req);
        HttpSession session = req.getSession();
        session.setAttribute("session", "session");

        //在ServletContext作用范围内设置一个名值对
        ServletContext context = this.getServletContext();
        context.setAttribute("context", "context");
    }
}
