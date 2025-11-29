package com.coder.servlet;

import com.coder.entity.MemberLevel;
import com.coder.service.MemberLevelService;
import com.coder.service.MemberLevelServiceImpl;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

@WebServlet("/MemberLevelServlet")
public class MemberLevelServlet extends BaseServlet {
    private MemberLevelService service;

    public MemberLevelServlet() {
        this.service = new MemberLevelServiceImpl();
    }

    public String deleteCheck(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String[] ids = req.getParameterValues("ids");
        if (ids == null) {
            return selectList(req, resp);
        }
        service.deleteCheck(ids);
        return selectList(req, resp);
    }

    public String update(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        MemberLevel memberLevel = new MemberLevel();
        try {
            BeanUtils.populate(memberLevel, req.getParameterMap());
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
        service.update(memberLevel);
        return selectList(req, resp);
    }

    public String preUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        System.out.println(id);
        MemberLevel memberLevel = service.selectById(Integer.valueOf(id));
        req.setAttribute("memberLevel", memberLevel);
        System.out.println(memberLevel);
        return "memberlevel_update.jsp";
    }

    public String delete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        service.remove(Integer.valueOf(id));
        return selectList(req, resp);
    }

    public String save(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        MemberLevel memberLevel = new MemberLevel();
        try {
            BeanUtils.populate(memberLevel, req.getParameterMap());
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
        service.insert(memberLevel);
        return selectList(req, resp);
    }

    public String selectList(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        List<MemberLevel> list = service.selectAll();
        req.setAttribute("list", list);
        return "memberlevel_list.jsp";

    }
}
