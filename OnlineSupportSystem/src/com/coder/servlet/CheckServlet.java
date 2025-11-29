package com.coder.servlet;

import com.coder.entity.OnlineSystem;
import com.coder.service.OnlineSystemService;
import com.coder.service.OnlineSystemServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/CheckServlet")
public class CheckServlet extends HttpServlet {
    private final OnlineSystemService service;

    public CheckServlet() {
        service = new OnlineSystemServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String os = req.getParameter("os");
        String soft = req.getParameter("soft");
        OnlineSystem login = service.login(email);
        HttpSession session = req.getSession();
        session.setAttribute("email", email);
        session.setAttribute("os", os);
        session.setAttribute("soft", soft);
        if (login == null) {
            req.getRequestDispatcher("reg.jsp").forward(req, resp);
        } else {
            session.setAttribute("name", login.getName());
            req.getRequestDispatcher("ViewServlet").forward(req, resp);
        }
    }
}
