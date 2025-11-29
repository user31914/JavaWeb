package com.coder.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ValueServlet")
public class ValueServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println(req.getAttribute("req"));
        System.out.println(req.getSession().getAttribute("session"));
        System.out.println(this.getServletContext().getAttribute("context"));

        System.out.println(this.getServletContext().getInitParameter("userName"));
    }
}
