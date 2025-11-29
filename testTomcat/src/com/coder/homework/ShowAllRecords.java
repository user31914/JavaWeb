package com.coder.homework;

import com.coder.dbUtils.DBUtils;
import com.coder.entity.Records;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/show")
public class ShowAllRecords extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        req.setCharacterEncoding("utf-8");
        resp.setCharacterEncoding("utf-8");
        PrintWriter writer = resp.getWriter();

        DataSource dataSource = DBUtils.getDataSource();
        QueryRunner queryRunner = new QueryRunner(dataSource);
        String sql = "SELECT id AS id, username AS username, " +
                "buy_time AS buyTime, buy_num AS buyNum, ip AS ip " +
                "FROM `buy_records`";
        BeanListHandler<Records> beanListHandler = new BeanListHandler<>(Records.class);
        try {
            List<Records> list = queryRunner.query(sql, beanListHandler);
            StringBuffer sb = new StringBuffer();
            sb.append("<table border=1 width='800px' align='center'>")
                    .append("<tr><td>id</td>").append("<td>username</td>")
                    .append("<td>buy_time</td>")
                    .append("<td>buy_num</td>").append("<td>ip</td></tr>");

            for (Records records : list) {
                sb.append("<tr><td>").append(records.getId()).append("</td>")
                        .append("<td>").append(records.getUsername()).append("</td>")
                        .append("<td>").append(records.getBuyTime()).append("</td>")
                        .append("<td>").append(records.getBuyNum()).append("</td>")
                        .append("<td>").append(records.getIp()).append("</td></tr>");
                System.out.print(records.getUsername()+"\t"+records.getBuyTime()+"\t"+records.getBuyNum());
            }
            sb.append("</table>");
            writer.write(sb.toString());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
