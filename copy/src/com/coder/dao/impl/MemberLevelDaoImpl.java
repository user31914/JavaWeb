package com.coder.dao.impl;

import com.coder.dao.MemberLevelDao;
import com.coder.entity.MemberLevel;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class MemberLevelDaoImpl implements MemberLevelDao {
    @Override
    public List<MemberLevel> selectList() {
        String sql = "select * from memberlevel";
        BeanListHandler<MemberLevel> beanListHandler = new BeanListHandler<>(MemberLevel.class);
        List<MemberLevel> list = null;
        try {
            list = getQueryRunner().query(sql, beanListHandler);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public boolean save(MemberLevel memberLevel) {
        String sql = "insert into memberlevel values(default,?,?,?,?)";
        try {
            int update = getQueryRunner().update(sql, memberLevel.getLevel(), memberLevel.getLow(),
                    memberLevel.getHigh(), memberLevel.getDiscount());
            return update > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "delete from memberlevel where id = ?";
        try {
            int update = getQueryRunner().update(sql, id);
            return update > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(MemberLevel memberLevel) {
        String sql = "update memberlevel set level = ?,low=?,high=?,discount=? where id = ?";
        int update = 0;
        try {
            update = getQueryRunner().update(sql, memberLevel.getLevel(), memberLevel.getLow(),
                    memberLevel.getHigh(), memberLevel.getDiscount(), memberLevel.getId());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return update > 0;
    }

    @Override
    public MemberLevel selectById(Integer id) {
        String sql = "select * from memberlevel where id = ?";
        MemberLevel query = null;
        try {
            query = getQueryRunner().query(sql, new BeanHandler<MemberLevel>(MemberLevel.class), id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return query;
    }

    @Override
    public boolean deleteCheck(String[] ids) {
        StringBuffer sbf = new StringBuffer("delete from memberlevel where id in (");
        for (String id : ids) {
            sbf.append(id).append(",");
        }
        sbf.setCharAt(sbf.length() - 1, ')');
        String sql = sbf.toString();
        try {
            int update = getQueryRunner().update(sql);
            return update > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
