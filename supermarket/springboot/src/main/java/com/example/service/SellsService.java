package com.example.service;

import com.example.entity.Category;
import com.example.entity.Goods;
import com.example.entity.Sells;
import com.example.mapper.GoodsMapper;
import com.example.mapper.SellsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Service
@Transactional // 类级别事务：确保库存更新和订单新增要么都成功，要么都回滚
public class SellsService {
    @Resource
    SellsMapper sellsMapper;
    @Resource
    GoodsMapper goodsMapper;
    @PostMapping("/add")
    public void add(Sells sells) {
        System.out.println("===== 接收到的Sells对象 =====");
        System.out.println("goodsId: " + sells.getGoodsId());
        System.out.println("count: " + sells.getCount());
        System.out.println("orderNo: " + sells.getOrderNo());
        System.out.println("customerName: " + sells.getCustomerName());
        System.out.println("time: " + sells.getTime());
        System.out.println("total: " + sells.getTotal());
        System.out.println("============================");
// 1. 校验入参：goodsId和售出数量不能为空
        if (sells.getGoodsId() == null || sells.getCount() == null || sells.getCount() <= 0) {
            throw new RuntimeException("商品ID和售出数量不能为空，且数量必须大于0");
        }

// 2. 根据goodsId查询商品（获取当前库存）
        Goods goods = goodsMapper.selectById(sells.getGoodsId());
        if (goods == null) {
            throw new RuntimeException("商品不存在，无法创建售出订单（商品ID：" + sells.getGoodsId() + "）");
        }

// 3. 校验库存是否足够
        if (goods.getCount() < sells.getCount()) {
            throw new RuntimeException("商品库存不足！当前库存：" + goods.getCount() + "，需售出：" + sells.getCount());
        }

// 4. 扣减商品库存（更新goods表的count字段）
// 先手动写更新SQL（后续可封装成goodsMapper.updateCount方法）
        goodsMapper.updateCount(sells.getGoodsId(), -sells.getCount());

// 5. 新增售出订单
        sellsMapper.add(sells);


    }

    public PageInfo<Sells> selectPage(Integer pageNum, Integer pageSize, Sells sells) {
        PageHelper.startPage(pageNum,pageSize);
        List<Sells> list = sellsMapper.selectAll(sells);
        return PageInfo.of(list);
    }

    public void update(Sells sells) {
        sellsMapper.update(sells);
    }

    public void delete(Integer id) {
        sellsMapper.deleteById(id);
    }
}
