package com.coder.service;

import com.coder.dao.MemberLevelDao;
import com.coder.dao.impl.MemberLevelDaoImpl;
import com.coder.entity.MemberLevel;

import java.util.List;

public class MemberLevelServiceImpl implements MemberLevelService {
    private MemberLevelDao memberLevelDao;

    public MemberLevelServiceImpl() {
        memberLevelDao = new MemberLevelDaoImpl();
    }

    @Override
    public List<MemberLevel> selectAll() {
        List<MemberLevel> memberLevelList = memberLevelDao.selectList();
        return memberLevelList;
    }

    @Override
    public boolean insert(MemberLevel memberLevel) {
        return memberLevelDao.save(memberLevel);
    }

    @Override
    public boolean remove(Integer id) {
        return memberLevelDao.delete(id);
    }

    @Override
    public MemberLevel selectById(Integer id) {
        return memberLevelDao.selectById(id);
    }

    @Override
    public boolean update(MemberLevel memberLevel) {
        return memberLevelDao.update(memberLevel);
    }

    @Override
    public boolean deleteCheck(String[] ids) {
        return memberLevelDao.deleteCheck(ids);
    }
}
