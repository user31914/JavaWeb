package com.coder.service;

import com.coder.entity.RoomInfo;

import java.util.List;

public interface RoomInfoService {
    List<RoomInfo> list();

    boolean insert(RoomInfo roomInfo);

    boolean remove(Integer id);

    boolean update(RoomInfo roomInfo);

    RoomInfo getRoomTypeById(Integer id);

    boolean removeCheck(String[] ids);
}
