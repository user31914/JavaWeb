package com.coder.servlet;

import com.coder.entity.RoomInfo;
import com.coder.entity.RoomType;
import com.coder.service.RoomInfoService;
import com.coder.service.RoomInfoServiceImpl;
import com.coder.service.RoomTypeService;
import com.coder.service.RoomTypeServiceImpl;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@MultipartConfig
@WebServlet(value = "/RoomInfoServlet", initParams = {@WebInitParam(name = "status", value = "1:有空,2:有客,3:空脏")})
public class RoomInfoServlet extends BaseServlet {
    private RoomInfoService service;
    private RoomTypeService roomTypeService;

    public RoomInfoServlet() {
        service = new RoomInfoServiceImpl();
        roomTypeService = new RoomTypeServiceImpl();
    }

    public String selectList(HttpServletRequest request, HttpServletResponse response) {
        List<RoomInfo> list = service.list();
        request.setAttribute("list", list);
        return "room_info_list.jsp";
    }

    public String preSave(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ServletConfig servletConfig = this.getServletConfig();
        String status = servletConfig.getInitParameter("status");
        String[] statuses = status.split(",");
        Map<String, String> map = new HashMap<>();
        for (String s : statuses) {
            map.put(s.split(":")[0], s.split(":")[1]);
        }

        //查询所有房间类型
        List<RoomType> list = roomTypeService.list();
        request.setAttribute("list", list);
        request.setAttribute("map", map);
        return "room_info_save.jsp";
    }

    public String save(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException, ServletException, IOException {
        RoomInfo roomInfo = new RoomInfo();
        Map<String, String[]> parameterMap = request.getParameterMap();
        BeanUtils.populate(roomInfo, parameterMap);
        String tid = request.getParameter("tid");
        roomInfo.setId(Integer.valueOf(tid));

        //获得工程的真实路径
        ServletContext context = request.getServletContext();
        String realPath = context.getRealPath("/");
        String path = realPath + "upload";
        File dir = new File(path);
        dir.mkdirs();
        //获得上传的文件
        Part pic = request.getPart("pic");
        String fileName = pic.getSubmittedFileName();
        String extName = fileName.substring(fileName.lastIndexOf("."));
        String preFix = String.valueOf(System.currentTimeMillis());
        fileName = preFix + extName;
        pic.write(path + "/" + fileName);
        roomInfo.setPic("/upload/" + fileName);
        service.insert(roomInfo);
        return selectList(request, response);
    }

    public String deleteCheck(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException {
        String[] ids = request.getParameterValues("ids");
        service.removeCheck(ids);
        return selectList(request, response);
    }

    public String delete(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException {
        String id = request.getParameter("id");
        service.remove(Integer.valueOf(id));
        return selectList(request, response);
    }

    public String preUpdate(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException {

        List<RoomType> list = roomTypeService.list();

        request.setAttribute("list", list);
        return "room_info_update.jsp";
    }

    public String update(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException {
        RoomInfo roomInfo = new RoomInfo();
        Map<String, String[]> parameterMap = request.getParameterMap();
        BeanUtils.populate(roomInfo, parameterMap);
        service.update(roomInfo);
        return selectList(request, response);
    }

    public void download(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException, IOException {
        System.out.println("进入下载");
        ///upload/1762678547555.jpg
        String path = request.getParameter("path");
        String realPath = this.getServletContext().getRealPath("/");
        String file = realPath + path;
        String fileName = path.substring(path.lastIndexOf("/") + 1);

        //设置响应的类型
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment;filename=\"" + fileName + "\"");
        OutputStream outputStream = response.getOutputStream();
        System.out.println(file);
        System.out.println(fileName);
        FileInputStream inputStream = new FileInputStream(file);
        byte[] buffer = new byte[1024];
        int length;
        while ((length = inputStream.read(buffer)) != -1) {
            outputStream.write(buffer, 0, length);
        }
        inputStream.close();
        outputStream.close();
    }
}
