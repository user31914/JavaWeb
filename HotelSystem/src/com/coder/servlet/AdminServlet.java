package com.coder.servlet;

import com.coder.entity.Admin;
import com.coder.service.AdminService;
import com.coder.service.AdminServiceImpl;
import com.coder.util.DateUtils;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet("/AdminServlet")
public class AdminServlet extends BaseServlet {
    private final AdminService service;

    public AdminServlet() {
        service = new AdminServiceImpl();
    }

    public String selectList(HttpServletRequest request, HttpServletResponse response) {
        List<Admin> list = service.selectAllAdmin();
        request.setAttribute("list", list);
        request.setAttribute("dateUtil", new DateUtils());
        return "admin_list.jsp";
    }

    public String save(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException {
        Admin admin = new Admin();
        BeanUtils.populate(admin, request.getParameterMap());
        admin.setPassword("123456");
        service.insert(admin);
        return selectList(request, response);
    }

    public String delete(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException {
        String id = request.getParameter("id");
        service.remove(Integer.valueOf(id));
        return selectList(request, response);
    }

    public String update(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException {
        Admin admin = new Admin();
        BeanUtils.populate(admin, request.getParameterMap());
        service.update(admin);
        return selectList(request, response);
    }

    public String preUpdate(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException {
        String id = request.getParameter("id");
        Admin admin = service.selectById(Integer.valueOf(id));
        request.setAttribute("admin", admin);
        return "admin_update.jsp";
    }

    public String login(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException {
        Admin admin = new Admin();
        BeanUtils.populate(admin, request.getParameterMap());
        admin = service.login(admin);
        if (admin == null) {
            request.setAttribute("msg", "账户或密码错误");
            return "login.jsp";
        }
        admin.setLasttime(LocalDateTime.now());
        service.updateLastTime(admin);
        return "index.jsp";
    }

    public String loginOut(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException {
        HttpSession session = request.getSession();
        session.removeAttribute("admin");
        session.invalidate();
        return "login_ajax.jsp";
    }

    public String deleteCheck(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException {
        String[] ids = request.getParameterValues("ids");
        service.removeCheck(ids);
        return selectList(request, response);
    }

    public void loginAjax(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException, IOException {

        Admin admin = new Admin();
        BeanUtils.populate(admin, request.getParameterMap());
        String pwd = admin.getPassword();
        admin = service.login(admin);
        PrintWriter out = response.getWriter();
        String rem = request.getParameter("rem");
        if (admin == null) {
            out.println(" {\"mgs\":\"fail\"}");
        } else {
            admin.setLasttime(LocalDateTime.now());
            service.updateLastTime(admin);
            if ("true".equals(rem)) {
                //记住当前用户的功能
                Cookie nameCookie = new Cookie("nameCookie", admin.getName());
                Cookie pwdCookie = new Cookie("pwdCookie", pwd);
                nameCookie.setMaxAge(60 * 60 * 24 * 7);//单位是秒
                pwdCookie.setMaxAge(60 * 60 * 24 * 7);
                response.addCookie(nameCookie);
                response.addCookie(pwdCookie);
            }

            //将当前用户保存在session中
            HttpSession session = request.getSession();
            session.setAttribute("admin", admin);
            out.println(" {\"mgs\":\"success\"}");
        }
    }
}
