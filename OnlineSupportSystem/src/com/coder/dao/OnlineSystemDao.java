package com.coder.dao;

import com.coder.entity.OnlineSystem;
import com.coder.util.DBUtils;
import org.apache.commons.dbutils.QueryRunner;

public interface OnlineSystemDao {
    default QueryRunner getQueryRunner() {
        return new QueryRunner(DBUtils.getDataSource());
    }

    OnlineSystem login(String email);

    boolean register(OnlineSystem onlineSystem);
}
