package com.coder.servlet;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class CountOnlineListener implements HttpSessionListener {
    private int count;

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        count += 1;
        se.getSession().getServletContext().setAttribute("count", count);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        count -= 1;
        se.getSession().getServletContext().setAttribute("count", count);
    }
}
