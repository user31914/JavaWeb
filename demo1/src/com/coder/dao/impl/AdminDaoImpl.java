package com.coder.dao.impl;

import com.coder.dao.AdminDao;
import com.coder.entity.Admin;
import com.coder.util.Md5Util;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class AdminDaoImpl implements AdminDao {
    @Override
    public List<Admin> selectList() {
        String sql = "select id,name,pwd,lasttime from admin";

        try {
            return getQueryRunner().query(sql, new BeanListHandler<Admin>(Admin.class));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean save(Admin admin) {
        LocalDateTime now = LocalDateTime.now();
        String sql = "insert into admin values(default,?,?,?)";
        try {
            int update = getQueryRunner().update(sql, admin.getName(), Md5Util.getMd5(admin.getPassword()), now);
            return update > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "delete from admin where id=?";
        try {
            int update = getQueryRunner().update(sql, id);
            return update > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(Admin admin) {
        String sql = "update admin set name=? where id=?";
        try {
            int update = getQueryRunner().update(sql, admin.getName(), admin.getId());
            return update > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Admin selectById(Integer id) {
        String sql = "select * from admin where id=?";
        Admin query;
        try {
            query = getQueryRunner().query(sql, new BeanHandler<>(Admin.class), id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return query;
    }

    @Override
    public boolean deleteCheck(String[] ids) {
        StringBuffer sbf = new StringBuffer("delete from admin where id in (");
        for (String id : ids) {
            sbf.append(id).append(",");
        }
        sbf.setCharAt(sbf.length() - 1, ')');
        String sql = sbf.toString();
        int update = 0;
        try {
            update = getQueryRunner().update(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return update > 0;

    }

    @Override
    public Admin login(Admin admin) {
        String sql = "select id,name,pwd,lasttime from admin where name=? and pwd=?";
        Admin query = null;
        try {
            query = getQueryRunner().query(sql, new BeanHandler<>(Admin.class), admin.getName(), Md5Util.getMd5(admin.getPassword()));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return query;
    }

    @Override
    public boolean updateLastTime(Admin admin) {
        String sql = "update admin set lasttime=? where id=?";
        try {
            int update = getQueryRunner().update(sql, admin.getLasttime(), admin.getId());
            return update > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
