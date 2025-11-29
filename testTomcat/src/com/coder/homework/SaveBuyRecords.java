package com.coder.homework;

import com.coder.dbUtils.DBUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.time.LocalDateTime;

@WebServlet("/save")
public class SaveBuyRecords extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      req.setCharacterEncoding("utf-8");
      resp.setCharacterEncoding("utf-8");
      resp.setContentType("text/html;charset=utf-8");
      PrintWriter writer = resp.getWriter();
      String ip = req.getRemoteAddr();
      boolean flag = isExist(ip);
      if (flag) {
          writer.write("<span style='background-color:red'>该IP地址已经购买过，请勿重复购买</span>");
          return;
      }
        String username = req.getParameter("username");
      String number = req.getParameter("number");
        String sql="insert into buy_records values(default,?,?,?,?)";
      QueryRunner qr = new QueryRunner(DBUtils.getDataSource());
        try {
            int update = qr.update(sql, username, LocalDateTime.now(), number, ip);
            writer.write(update>0?"保存成功":"保存失败");
            writer.write("<br><a href='show'>查看所有购买记录</a>");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    public static boolean isExist(String ip){
        String sql = "select count(*) from buy_records where ip = ?";
        QueryRunner qr = new QueryRunner(DBUtils.getDataSource());
        ScalarHandler<Long> scalarHandler=new ScalarHandler<>();
        try {
            Long query = qr.query(sql, scalarHandler,ip);
            if(query == 0){
                return false;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return true;
    }
}
