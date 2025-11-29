package com.coder.service;

import com.coder.entity.OnlineSystem;

public interface OnlineSystemService {
    OnlineSystem login(String email);

    boolean register(OnlineSystem onlineSystem);
}
