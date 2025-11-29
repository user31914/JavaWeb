package com.coder.dao.impl;

import com.coder.dao.OnlineSystemDao;
import com.coder.entity.OnlineSystem;
import org.apache.commons.dbutils.handlers.BeanHandler;

import java.sql.SQLException;

public class OnlineSystemDaoImpl implements OnlineSystemDao {
    @Override
    public OnlineSystem login(String email) {
        String sql = "select * from onlinesystem where email= ?";
        BeanHandler beanHandler = new BeanHandler(OnlineSystem.class);
        OnlineSystem query = null;
        try {
            query = (OnlineSystem) getQueryRunner().query(sql, beanHandler, email);
            return query;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean register(OnlineSystem onlineSystem) {
        String sql = "insert into onlinesystem values(default,?,?)";
        try {
            int update = getQueryRunner().update(sql, onlineSystem.getName(), onlineSystem.getEmail());
            return update > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
