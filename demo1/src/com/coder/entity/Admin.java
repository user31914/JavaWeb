package com.coder.entity;

import java.time.LocalDateTime;

public class Admin {
    private Integer id;
    private String name;
    private String password;
    private LocalDateTime lasttime;

    public Admin() {
    }

    public Admin(Integer id, String name, String password, LocalDateTime lasttime) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.lasttime = lasttime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getLasttime() {
        return lasttime;
    }

    public void setLasttime(LocalDateTime lasttime) {
        this.lasttime = lasttime;
    }

}
