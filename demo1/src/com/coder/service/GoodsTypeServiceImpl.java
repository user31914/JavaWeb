package com.coder.service;

import com.coder.dao.GoodsTypeDao;
import com.coder.dao.impl.GoodsTypeDaoImpl;
import com.coder.entity.GoodsType;

import java.util.List;

public class GoodsTypeServiceImpl implements GoodsTypeService {
    private GoodsTypeDao goodsTypeDao;
    public GoodsTypeServiceImpl(){
        goodsTypeDao = new GoodsTypeDaoImpl();
    }
    @Override
    public List<GoodsType> selectAll() {
        List<GoodsType> goodsTypes = goodsTypeDao.selectList();
        return goodsTypes;
    }

    @Override
    public boolean insert(GoodsType goodsType) {
        boolean result = goodsTypeDao.save(goodsType);
        return result;
    }

    @Override
    public boolean remove(Integer id) {
        return goodsTypeDao.delete(id);
    }

    @Override
    public GoodsType selectById(Integer id) {
        GoodsType goodsType = goodsTypeDao.selectById(id);
        return goodsType;
    }

    @Override
    public boolean update(GoodsType goodsType) {
        return goodsTypeDao.update(goodsType);
    }

    @Override
    public boolean deleteCheck(String[] ids) {
        boolean b = goodsTypeDao.deleteCheck(ids);
        return b;
    }


}
