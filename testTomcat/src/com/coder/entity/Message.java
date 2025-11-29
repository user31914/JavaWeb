package com.coder.entity;

import java.time.LocalDateTime;

public class Message {
    private Integer id;
    private String nickname;
    private String content;
    private String ip;
    private LocalDateTime mtime;

    public Message() {
    }

    public Message(Integer id, String nickname, String content, String ip, LocalDateTime mtime) {
        this.id = id;
        this.nickname = nickname;
        this.content = content;
        this.ip = ip;
        this.mtime = mtime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public LocalDateTime getMtime() {
        return mtime;
    }

    public void setMtime(LocalDateTime mtime) {
        this.mtime = mtime;
    }
}
