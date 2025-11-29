package com.coder.entity;

import java.time.LocalDateTime;

public class Records {
    private Integer id;
    private String username;
    private LocalDateTime buyTime;
    private Integer buyNum;
    private String ip;

    public Records() {
    }

    public Records(Integer id, String username, LocalDateTime buyTime, Integer buyNum, String ip) {
        this.id = id;
        this.username = username;
        this.buyTime = buyTime;
        this.buyNum = buyNum;
        this.ip = ip;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }


    public LocalDateTime getBuyTime() {
        return buyTime;
    }

    public void setBuyTime(LocalDateTime buyTime) {
        this.buyTime = buyTime;
    }

    public Integer getBuyNum() {
        return buyNum;
    }

    public void setBuyNum(Integer buyNum) {
        this.buyNum = buyNum;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }


}
