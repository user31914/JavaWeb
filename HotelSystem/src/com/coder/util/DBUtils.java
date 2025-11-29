package com.coder.util;

import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class DBUtils {

    public static final String DRIVER_CLASS;
    public static final String URL;
    public static final String USERNAME;
    public static final String PASSWORD;

    static {
        ResourceBundle rb = ResourceBundle.getBundle("com.coder.util/db");
        DRIVER_CLASS = rb.getString("jdbc.driver");
        URL = rb.getString("jdbc.url");
        USERNAME = rb.getString("jdbc.username");
        PASSWORD = rb.getString("jdbc.password");
    }
    public static DataSource getDataSource() {
        HikariDataSource ds = new HikariDataSource();
        ds.setDriverClassName(DRIVER_CLASS);
        ds.setJdbcUrl(URL);
        ds.setUsername(USERNAME);
        ds.setPassword(PASSWORD);
        return ds;
    }

//    public static void main(String[] args) {
//        try {
//            System.out.println(getDataSource().getConnection());
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }
}
