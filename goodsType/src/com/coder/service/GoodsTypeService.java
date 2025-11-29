package com.coder.service;

import com.coder.entity.GoodsType;

import java.util.List;

public interface GoodsTypeService {
    List<GoodsType> selectAll();
    boolean insert(GoodsType goodsType);
    boolean remove(Integer id);
    GoodsType selectById(Integer id);
    boolean update(GoodsType goodsType);
    boolean deleteCheck(String []ids);
}
