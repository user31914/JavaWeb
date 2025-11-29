package com.coder.service;

import com.coder.dao.OnlineSystemDao;
import com.coder.dao.impl.OnlineSystemDaoImpl;
import com.coder.entity.OnlineSystem;

public class OnlineSystemServiceImpl implements OnlineSystemService {
    private OnlineSystemDao onlineSystemDao;

    public OnlineSystemServiceImpl() {
        onlineSystemDao = new OnlineSystemDaoImpl();
    }

    @Override
    public OnlineSystem login(String email) {
        OnlineSystem login = onlineSystemDao.login(email);
        return login;
    }

    @Override
    public boolean register(OnlineSystem onlineSystem) {
        return onlineSystemDao.register(onlineSystem);
    }
}
