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

@WebServlet("/RegServlet")
public class RegServlet extends HttpServlet {
    private final OnlineSystemService service;

    public RegServlet() {
        service = new OnlineSystemServiceImpl();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        OnlineSystem system = new OnlineSystem();
        HttpSession session = req.getSession();
        String email = (String) session.getAttribute("email");
        String name = req.getParameter("name");
        system.setEmail(email);
        system.setName(name);
        session.setAttribute("name", name);
        service.register(system);
        req.getRequestDispatcher("ViewServlet").forward(req, resp);
    }
}
