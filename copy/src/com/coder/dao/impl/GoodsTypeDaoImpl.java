package com.coder.dao.impl;

import com.coder.dao.GoodsTypeDao;
import com.coder.entity.GoodsType;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class GoodsTypeDaoImpl implements GoodsTypeDao {
    @Override
    public List<GoodsType> selectList() {
        String sql = "select * from goodstype";
        BeanListHandler<GoodsType> beanListHandler = new BeanListHandler<>(GoodsType.class);
        List<GoodsType> list = null;
        try {
            list = getQueryRunner().query(sql, beanListHandler);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public boolean save(GoodsType goodsType) {
        String sql = "insert into goodstype values(default,?)";
        try {
            int update = getQueryRunner().update(sql, goodsType.getTypeName());
            return update > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "delete from goodstype where id = ?";
        try {
            int update = getQueryRunner().update(sql, id);
            return update > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(GoodsType goodsType) {
        String sql = "update goodstype set typeName = ? where id = ?";
        int update = 0;
        try {
            update = getQueryRunner().update(sql, goodsType.getTypeName(), goodsType.getId());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return update > 0;
    }

    @Override
    public GoodsType selectById(Integer id) {
        String sql = "select * from goodstype where id = ?";
        GoodsType query = null;
        try {
            query = getQueryRunner().query(sql, new BeanHandler<GoodsType>(GoodsType.class), id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return query;
    }

    @Override
    public boolean deleteCheck(String[] ids) {
        StringBuffer sbf = new StringBuffer("delete from goodstype where id in (");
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
