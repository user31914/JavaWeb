package com.coder.dbUtils;

import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

public class DBUtils {
    public static DataSource getDataSource() {
        HikariDataSource ds = new HikariDataSource();
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setJdbcUrl("jdbc:mysql://localhost:3306/szb");
        ds.setUsername("root");
        ds.setPassword("123456");
        return ds;
    }
}
