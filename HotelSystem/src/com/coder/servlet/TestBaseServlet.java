package com.coder.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/TestBaseServlet")
public class TestBaseServlet extends BaseServlet {
    public void save(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("调用save方法");
    }
    public void delete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("调用delete方法");
    }
    public String select(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        return "index.jsp";
    }
    public String view(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        return "forward:index.jsp";
    }
    public String selectAll(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        return "hh:index.jsp";
    } public String selectView(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        return "redirect:index.jsp";
    }

}
