package com.coder.dao;

import com.coder.entity.Admin;
import com.coder.util.DBUtils;
import org.apache.commons.dbutils.QueryRunner;

import java.util.List;

public interface AdminDao {
    default QueryRunner getQueryRunner() {
        return new QueryRunner(DBUtils.getDataSource());
    }

    List<Admin> selectList();

    boolean save(Admin admin);

    boolean delete(Integer id);

    boolean update(Admin admin);

    Admin selectById(Integer id);

    boolean deleteCheck(String[] ids);

    Admin login(Admin admin);

    boolean updateLastTime(Admin admin);
}
