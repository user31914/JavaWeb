package com.coder.entity;

public class MemberLevel {
    private Integer id;
    private String level;
    private Integer low;
    private Integer high;
    private double discount;

    public MemberLevel() {
    }

    public MemberLevel(Integer id, String level, Integer low, Integer high, double discount) {
        this.id = id;
        this.level = level;
        this.low = low;
        this.high = high;
        this.discount = discount;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public Integer getLow() {
        return low;
    }

    public void setLow(Integer low) {
        this.low = low;
    }

    public Integer getHigh() {
        return high;
    }

    public void setHigh(Integer high) {
        this.high = high;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    @Override
    public String toString() {
        return "MemberLevel{" +
                "id=" + id +
                ", level='" + level + '\'' +
                ", low=" + low +
                ", high=" + high +
                ", discount=" + discount +
                '}';
    }
}
