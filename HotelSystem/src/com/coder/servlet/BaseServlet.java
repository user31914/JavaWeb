package com.coder.servlet;

import com.mysql.cj.util.StringUtils;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class BaseServlet extends HttpServlet {
   @Override
   protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       req.setCharacterEncoding("UTF-8");
       resp.setCharacterEncoding("UTF-8");
       resp.setContentType("text/html;charset=UTF-8");
       String flag = req.getParameter("flag");
       if (StringUtils.isNullOrEmpty(flag)) {
           throw new  RuntimeException("请正确传参");
       }
       Class<? extends BaseServlet> aClass = this.getClass();
       try {
           Method method = aClass.getDeclaredMethod(flag, HttpServletRequest.class, HttpServletResponse.class);
           String invoke = (String)method.invoke(this, req, resp);
           if(invoke == null){
               return;
           }
           int index = invoke.indexOf(":");
           if(index != -1){
               String type = invoke.substring(0,index);
               String path = invoke.substring(index+1);
               if("forward".equalsIgnoreCase(type)){
                   req.getRequestDispatcher(path).forward(req, resp);
               }
               else if("redirect".equalsIgnoreCase(type)){
                   resp.sendRedirect(path);
               }
               else {
                   throw  new RuntimeException("当前操作前缀不支持");
               }
           }
           else{
               req.getRequestDispatcher(invoke).forward(req, resp);
           }
       } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
           throw new RuntimeException(e);
       }
   }
}
