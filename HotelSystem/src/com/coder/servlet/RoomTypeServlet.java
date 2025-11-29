package com.coder.servlet;

import com.coder.entity.RoomType;
import com.coder.service.RoomTypeService;
import com.coder.service.RoomTypeServiceImpl;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

@WebServlet("/RoomTypeServlet")
public class RoomTypeServlet extends BaseServlet {
    private RoomTypeService service;

    public RoomTypeServlet() {
        this.service = new RoomTypeServiceImpl();
    }

    public void selectByTid(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String tid = request.getParameter("tid");
        RoomType roomType = service.getRoomTypeById(Integer.parseInt(tid));
        PrintWriter writer = response.getWriter();
        writer.println("{\"price\":" + roomType.getPrice() + ",\"deposit\":" + roomType.getDeposit() + "}");
    }

    public String deleteCheck(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String[] ids = req.getParameterValues("ids");
        if (ids == null) {
            return selectList(req, resp);
        }
        service.removeCheck(ids);
        return selectList(req, resp);
    }

    public String update(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RoomType roomType = new RoomType();
        try {
            BeanUtils.populate(roomType, req.getParameterMap());
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
        service.update(roomType);
        return selectList(req, resp);
    }

    public String preUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        RoomType roomType = service.getRoomTypeById(Integer.valueOf(id));
        req.setAttribute("roomType", roomType);
        return "room_type_update.jsp";


    }

    public String delete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        service.remove(Integer.valueOf(id));
        return selectList(req, resp);
    }

    public String save(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        RoomType roomType = new RoomType();
        try {
            BeanUtils.populate(roomType, req.getParameterMap());
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
        service.insert(roomType);
        return selectList(req, resp);
    }

    public String selectList(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        List<RoomType> list = service.list();
        req.setAttribute("list", list);
        return "room_type_list.jsp";

    }
}
