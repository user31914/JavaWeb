package com.coder.entity;

public class RoomType {
    private Integer id;
    private String type;
    private Integer price;
    private Integer deposit;
    private Integer bedNum;
    private String remark;

    public RoomType() {
    }

    public RoomType(Integer id, String type, Integer price, Integer deposit, Integer bedNum, String remark) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.deposit = deposit;
        this.bedNum = bedNum;
        this.remark = remark;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public Integer getDeposit() {
        return deposit;
    }

    public void setDeposit(Integer deposit) {
        this.deposit = deposit;
    }

    public Integer getBedNum() {
        return bedNum;
    }

    public void setBedNum(Integer bedNum) {
        this.bedNum = bedNum;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
