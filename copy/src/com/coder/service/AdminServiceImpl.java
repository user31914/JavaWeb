package com.coder.service;

import com.coder.dao.AdminDao;
import com.coder.dao.impl.AdminDaoImpl;
import com.coder.entity.Admin;

import java.util.List;

public class AdminServiceImpl implements AdminService {
    private AdminDao adminDao;

    public AdminServiceImpl() {
        adminDao = new AdminDaoImpl();
    }

    @Override
    public List<Admin> selectAllAdmin() {
        List<Admin> admins = adminDao.selectList();
        return admins;
    }

    @Override
    public boolean insert(Admin admin) {
        return adminDao.save(admin);
    }

    @Override
    public boolean remove(Integer id) {
        return adminDao.delete(id);
    }

    @Override
    public boolean update(Admin admin) {
        return adminDao.update(admin);
    }

    @Override
    public Admin selectById(Integer id) {
        Admin admin = adminDao.selectById(id);
        return admin;
    }

    @Override
    public boolean removeCheck(String[] ids) {
        return adminDao.deleteCheck(ids);
    }

    @Override
    public Admin login(Admin admin) {
        return adminDao.login(admin);
    }

    @Override
    public boolean updateLastTime(Admin admin) {
        return adminDao.updateLastTime(admin);
    }
}
