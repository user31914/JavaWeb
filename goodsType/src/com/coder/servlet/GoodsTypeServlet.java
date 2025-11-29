package com.coder.servlet;

import com.coder.entity.GoodsType;
import com.coder.service.GoodsTypeService;
import com.coder.service.GoodsTypeServiceImpl;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebServlet("/goods")
public class GoodsTypeServlet extends HttpServlet {
    private GoodsTypeService service;

    public GoodsTypeServlet() {
        service = new GoodsTypeServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        String flag = req.getParameter("flag");
        if ("delete".equals(flag)) {
            delete(req, resp);
        } else if ("save".equals(flag)) {
            save(req, resp);
        } else if ("preUpdate".equals(flag)) {
            preUpdate(req, resp);
        } else if ("update".equals(flag)) {
            update(req, resp);
        } else if ("deleteCheck".equals(flag)) {
            deleteCheck(req, resp);
        } else{
            selectList(req, resp);
        }

    }

    private void deleteCheck(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String []ids=req.getParameterValues("ids");
        service.deleteCheck(ids);
        selectList(req,resp);
    }

    private void update(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        String type = req.getParameter("type");
        GoodsType goodsType = new GoodsType(Integer.valueOf(id),type);
        service.update(goodsType);
        selectList(req,resp);
    }

    private void preUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
     String id = req.getParameter("id");
        GoodsType goodsType = service.selectById(Integer.valueOf(id));
        req.setAttribute("goodsType", goodsType);
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("goods_type_update.jsp");
        requestDispatcher.forward(req,resp);
    }

    private void save(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String type = req.getParameter("type");
        GoodsType goodsType = new GoodsType();
        goodsType.setTypeName(type);
        service.insert(goodsType);
        selectList(req, resp);
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        service.remove(Integer.valueOf(id));
        selectList(req, resp);
    }

    private void selectList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<GoodsType> list = service.selectAll();
        req.setAttribute("list", list);
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("goods_type_list.jsp");
        requestDispatcher.forward(req, resp);

    }
}
