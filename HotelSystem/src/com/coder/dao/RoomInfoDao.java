package com.coder.dao;

import com.coder.entity.RoomInfo;
import com.coder.util.DBUtils;
import org.apache.commons.dbutils.QueryRunner;

import java.util.List;

public interface RoomInfoDao {
    default QueryRunner getQueryRunner() {
        return new QueryRunner(DBUtils.getDataSource());
    }

    List<RoomInfo> selectList();

    boolean save(RoomInfo roomInfo);

    boolean delete(Integer id);

    boolean update(RoomInfo roomInfo);

    RoomInfo selectById(Integer id);

    boolean deleteCheck(String[] ids);
}
