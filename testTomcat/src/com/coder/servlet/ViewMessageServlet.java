package com.coder.servlet;

import com.coder.entity.Message;
import com.zaxxer.hikari.HikariDataSource;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

@WebServlet(value = "/view")
public class ViewMessageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //设置字符编码和文本类型
        //获取响应打印流
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        //获得dataSource
        HikariDataSource hikariDataSource = new HikariDataSource();
        hikariDataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        hikariDataSource.setJdbcUrl("jdbc:mysql://localhost:3306/szb");
        hikariDataSource.setUsername("root");
        hikariDataSource.setPassword("123456");

        QueryRunner queryRunner = new QueryRunner(hikariDataSource);
        String sql = "select id,nickname,content,ip,mtime from message order by mtime desc";
        BeanListHandler<Message> beanListHandler = new BeanListHandler<>(Message.class);
        try {
            List<Message> query = queryRunner.query(sql, beanListHandler);
            StringBuffer sb = new StringBuffer();
            sb.append("<table border='1' width='800px' align='center'>")
                    .append("<tr><td>序号</td>")
                    .append("<td>昵称</td>")
                    .append("<td>留言</td>")
                    .append("<td>IP</td>")
                    .append("<td>时间</td></tr>");

            int index = 1;
            for (Message message : query) {
                sb.append("<tr><td>").append(index++).append("</td>")
                        .append("<td>").append(message.getNickname()).append("</td>")
                        .append("<td>").append(message.getContent()).append("</td>")
                        .append("<td>").append(message.getIp()).append("</td>")
                        .append("<td>").append(message.getMtime()).append("</td></tr>");
            }
            sb.append("</table>");
            sb.append("<a  href='message.html'>继续留言</a>");
            out.println(sb);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
