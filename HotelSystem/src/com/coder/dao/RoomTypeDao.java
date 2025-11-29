package com.coder.dao;

import com.coder.entity.RoomType;
import com.coder.util.DBUtils;
import org.apache.commons.dbutils.QueryRunner;

import java.util.List;

public interface RoomTypeDao {
     default QueryRunner getQueryRunner(){
        return new QueryRunner(DBUtils.getDataSource());
    }
    List<RoomType> selectList();
    boolean save(RoomType roomType);
    boolean delete(Integer id);
    boolean update(RoomType roomType);
    RoomType selectById(Integer id);
    boolean  deleteCheck(String []ids);
}
