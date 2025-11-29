package com.coder.dao.impl;

import com.coder.dao.RoomTypeDao;
import com.coder.entity.RoomType;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class RoomTypeDaoImpl implements RoomTypeDao {
    @Override
    public List<RoomType> selectList() {
        String sql = "select * from roomtype";
        QueryRunner qr = getQueryRunner();
        List<RoomType>list = null;
        try {
            list=  qr.query(sql, new BeanListHandler<RoomType>(RoomType.class));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public boolean save(RoomType roomType) {
       String sql = "insert into roomtype values(default,?,?,?,?,?)";
       QueryRunner qr = getQueryRunner();
        int update = 0;
        try {
            update = qr.update(sql, roomType.getType(), roomType.getPrice(), roomType.getDeposit(), roomType.getBedNum(), roomType.getRemark());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        if (update >0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "delete from roomtype where id=?";
        try {
            int update = getQueryRunner().update(sql, id);
            return update > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(RoomType roomType) {
        String sql = "update  roomtype set type=?,price=?,deposit=?,bedNum=?,remark=?  where id=?";

        try {
            int update = getQueryRunner().update(sql, roomType.getType(), roomType.getPrice(), roomType.getDeposit(), roomType.getBedNum(),
                    roomType.getRemark(), roomType.getId());
            return update > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public RoomType selectById(Integer id) {
       String sql = "select * from roomtype where id=?";
        RoomType query=null;
        try {
              query = getQueryRunner().query(sql, id, new BeanHandler<RoomType>(RoomType.class));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return query;
    }

    @Override
    public boolean deleteCheck(String[] ids) {
        StringBuffer sbf = new StringBuffer("delete from roomtype where id in(");
        if(ids.length<=0){
            return false;
        }
        for (String id : ids) {
           sbf.append(id).append(",");
        }
        sbf.setCharAt(sbf.length() - 1, ')');
        try {
            int update = getQueryRunner().update(sbf.toString());
            return update > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
