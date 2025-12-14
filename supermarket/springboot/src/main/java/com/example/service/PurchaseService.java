package com.example.service;

import com.example.entity.Goods;
import com.example.entity.Purchase;
import com.example.entity.Sells;
import com.example.mapper.GoodsMapper;
import com.example.mapper.PurchaseMapper;
import com.example.mapper.SellsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
@Service
public class PurchaseService {
    @Resource
    PurchaseMapper purchaseMapper;
    @Resource
    GoodsMapper goodsMapper;
    @PostMapping("/add")
    public void add(Purchase purchase) {

// 1. 校验入参：goodsId不能为空
        if (purchase.getGoodsId() == null) {
            throw new RuntimeException("商品ID不能为空");
        }

// 2. 根据goodsId查询商品（获取当前库存）
        Goods goods = goodsMapper.selectById(purchase.getGoodsId());
        if (goods == null) {
            throw new RuntimeException("商品不存在，无法创建售出订单（商品ID：" + purchase.getGoodsId() + "）");
        }


// 3. 增加商品库存（更新goods表的count字段）
// 先手动写更新SQL（后续可封装成goodsMapper.updateCount方法）
        goodsMapper.updateCount(purchase.getGoodsId(), purchase.getCount());

// 5. 新增售出订单
        purchaseMapper.add(purchase);


    }

    public PageInfo<Purchase> selectPage(Integer pageNum, Integer pageSize, Purchase purchase) {
        PageHelper.startPage(pageNum,pageSize);
        List<Purchase> list = purchaseMapper.selectAll(purchase);
        return PageInfo.of(list);
    }

    public void update(Purchase purchase) {
        purchaseMapper.update(purchase);
    }

    public void delete(Integer id) {
        purchaseMapper.deleteById(id);
    }
}
