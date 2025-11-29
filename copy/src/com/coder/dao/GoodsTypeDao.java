package com.coder.dao;

import com.coder.entity.GoodsType;
import com.coder.util.DBUtils;
import org.apache.commons.dbutils.QueryRunner;

import java.util.List;

public interface GoodsTypeDao {
    default QueryRunner getQueryRunner(){
        return new QueryRunner(DBUtils.getDataSource());
    }
    List<GoodsType> selectList();
    boolean save(GoodsType goodsType);
    boolean delete(Integer id);
    boolean update(GoodsType goodsType);
    GoodsType selectById(Integer id);
    boolean  deleteCheck(String []ids);
}
