package com.coder.dao.impl;

import com.coder.dao.RoomInfoDao;
import com.coder.entity.RoomInfo;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class RoomInfoDaoImpl implements RoomInfoDao {
    @Override
    public List<RoomInfo> selectList() {
        List<RoomInfo> list = null;
        String sql = "select t.type,i.* from roominfo as i join roomtype as t on i.tid=t.id";
        try {
            list = getQueryRunner().query(sql, new BeanListHandler<>(RoomInfo.class));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public boolean save(RoomInfo roomInfo) {
        String sql = "insert into roominfo values(default,?,?,?,?,?,?,?,?,?)";
        try {
            int update = getQueryRunner().update(sql, roomInfo.getLevel(), roomInfo.getTid(), roomInfo.getRoomNum(),
                    roomInfo.getPrice(), roomInfo.getDeposit(), roomInfo.getTel(), roomInfo.getStatus(),
                    roomInfo.getRemark(), roomInfo.getPic());
            return update > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "delete from roominfo where id=?";
        try {
            int update = getQueryRunner().update(sql, id);
            return update > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean update(RoomInfo roomInfo) {
        String sql = "update roominfo set level=?,tid=?,roomnum=?,price=?,deposit=?,tel=?,status=?,remark=?,pic=? where id=?";
        try {
            int update = getQueryRunner().update(sql, roomInfo.getLevel(), roomInfo.getTid(), roomInfo.getRoomNum(), roomInfo.getPrice(),
                    roomInfo.getDeposit(), roomInfo.getTel(), roomInfo.getStatus(), roomInfo.getRemark(), roomInfo.getPic());
            return update > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public RoomInfo selectById(Integer id) {
        String sql = "select * from roominfo where id=?";
        RoomInfo query = null;
        try {
            query = getQueryRunner().query(sql, new BeanHandler<RoomInfo>(RoomInfo.class), id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return query;
    }

    @Override
    public boolean deleteCheck(String[] ids) {
        StringBuffer sql = new StringBuffer("delete from roominfo where id in (");
        for (String id : ids) {
            sql.append(id).append(",");
        }
        sql.setCharAt(sql.length() - 1, ')');
        int update = 0;
        try {
            update = getQueryRunner().update(String.valueOf(sql));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return update > 0;
    }
}
