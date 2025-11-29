package com.coder.service;

import com.coder.entity.MemberLevel;

import java.util.List;

public interface MemberLevelService {
    List<MemberLevel> selectAll();

    boolean insert(MemberLevel memberLevel);

    boolean remove(Integer id);

    MemberLevel selectById(Integer id);

    boolean update(MemberLevel memberLevel);

    boolean deleteCheck(String[] ids);
}
