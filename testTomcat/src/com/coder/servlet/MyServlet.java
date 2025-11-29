package com.coder.servlet;

import com.zaxxer.hikari.HikariDataSource;
import org.apache.commons.dbutils.QueryRunner;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.time.LocalDateTime;

@WebServlet(name = "MyServlet", value = "/x")
public class MyServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("进入doPost方法执行");
        //设置请求编码
        req.setCharacterEncoding("UTF-8");
        //设置响应编码
        resp.setCharacterEncoding("UTF-8");
        //设置响应内容类型
        resp.setContentType("text/html;charset=UTF-8");

        //获取请求结果
      String name = req.getParameter("nickName");
      String content = req.getParameter("content");
      //获取请求的ip地址
        String ip=req.getRemoteAddr();

      //获取输出打印流
      PrintWriter writer = resp.getWriter();

        //获取数据源
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/szb");
        dataSource.setUsername("root");
        dataSource.setPassword("123456");

        //获取apache DBUtils中的QueryRunner工具类
        QueryRunner queryRunner = new QueryRunner(dataSource);
        String sql="insert into message(nickname,content,ip,mtime) values(?,?,?,?)";
        try {
            int update = queryRunner.update(sql, name, content,ip, LocalDateTime.now());
            if(update>0){
                writer.println("留言成功");
                writer.println("<br><a href='view'>查看留言</a>");
            }
            else{
                writer.println("留言失败");
                writer.println("<br><a href='view'>查看留言</a>");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
