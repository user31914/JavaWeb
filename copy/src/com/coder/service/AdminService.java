package com.coder.service;

import com.coder.entity.Admin;

import java.util.List;

public interface AdminService {
    List<Admin> selectAllAdmin();

    boolean insert(Admin admin);

    boolean remove(Integer id);

    boolean update(Admin admin);

    Admin selectById(Integer id);

    boolean removeCheck(String[] ids);

    Admin login(Admin admin);

    boolean updateLastTime(Admin admin);
}
