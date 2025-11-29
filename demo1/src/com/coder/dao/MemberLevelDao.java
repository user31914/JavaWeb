package com.coder.dao;

import com.coder.entity.MemberLevel;
import com.coder.util.DBUtils;
import org.apache.commons.dbutils.QueryRunner;

import java.util.List;

public interface MemberLevelDao {
    default QueryRunner getQueryRunner() {
        return new QueryRunner(DBUtils.getDataSource());
    }

    List<MemberLevel> selectList();

    boolean save(MemberLevel memberLevel);

    boolean delete(Integer id);

    boolean update(MemberLevel memberLevel);

    MemberLevel selectById(Integer id);

    boolean deleteCheck(String[] ids);
}
