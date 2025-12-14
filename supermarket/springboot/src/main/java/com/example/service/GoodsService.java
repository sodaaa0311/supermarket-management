package com.example.service;

import com.example.common.Result;
import com.example.entity.Category;
import com.example.entity.Goods;
import com.example.mapper.GoodsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoodsService {
    @Resource
    private GoodsMapper goodsMapper;

    public void add(Goods goods) {
        goodsMapper.insert(goods);
    }


    public void update(Goods goods) {
        goodsMapper.update(goods);
    }

    public PageInfo<Goods> select(Integer pageNum, Integer pageSize, Goods goods) {
        PageHelper.startPage(pageNum,pageSize);
        List<Goods> list=goodsMapper.selectAll(goods);
        return PageInfo.of(list);
    }

    public void delete(Integer id) {
        goodsMapper.deleteById(id);
    }

    public List<Goods> selectAll(Goods goods) {
        return goodsMapper.selectAll(goods);
    }

    public List<Goods> selectName() {
        return goodsMapper.selectName();
    }
}
