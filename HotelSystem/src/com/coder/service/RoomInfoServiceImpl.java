package com.coder.service;

import com.coder.dao.RoomInfoDao;
import com.coder.dao.impl.RoomInfoDaoImpl;
import com.coder.entity.RoomInfo;

import java.util.List;

public class RoomInfoServiceImpl implements RoomInfoService {
    private RoomInfoDao roomInfoDao;

    public RoomInfoServiceImpl() {
        roomInfoDao = new RoomInfoDaoImpl();
    }

    @Override
    public List<RoomInfo> list() {
        return roomInfoDao.selectList();
    }

    @Override
    public boolean insert(RoomInfo roomInfo) {
        return roomInfoDao.save(roomInfo);
    }

    @Override
    public boolean remove(Integer id) {
        return roomInfoDao.delete(id);
    }

    @Override
    public boolean update(RoomInfo roomInfo) {
        return roomInfoDao.update(roomInfo);
    }

    @Override
    public RoomInfo getRoomTypeById(Integer id) {
        return roomInfoDao.selectById(id);
    }

    @Override
    public boolean removeCheck(String[] ids) {
        return roomInfoDao.deleteCheck(ids);
    }
}
