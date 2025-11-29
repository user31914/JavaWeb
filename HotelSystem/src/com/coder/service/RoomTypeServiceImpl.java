package com.coder.service;

import com.coder.dao.RoomTypeDao;
import com.coder.dao.impl.RoomTypeDaoImpl;
import com.coder.entity.RoomType;

import java.util.List;

public class RoomTypeServiceImpl implements RoomTypeService {
    private RoomTypeDao roomTypeDao;

    public RoomTypeServiceImpl() {
        roomTypeDao = new RoomTypeDaoImpl();
    }

    @Override
    public List<RoomType> list() {
        return roomTypeDao.selectList();
    }

    @Override
    public boolean insert(RoomType roomType) {
        return roomTypeDao.save(roomType);
    }

    @Override
    public boolean remove(Integer id) {
        boolean delete = roomTypeDao.delete(id);
        return delete;
    }

    @Override
    public boolean update(RoomType roomType) {
        boolean update = roomTypeDao.update(roomType);
        return update;
    }

    @Override
    public RoomType getRoomTypeById(Integer id) {
        RoomType roomType = roomTypeDao.selectById(id);
        return roomType;
    }

    @Override
    public boolean removeCheck(String[] ids) {
        return roomTypeDao.deleteCheck(ids);
    }

    @Override
    public RoomType getTid(Integer id) {
        return roomTypeDao.selectById(id);
    }
}
