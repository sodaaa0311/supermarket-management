package com.example.mapper;

import com.example.entity.Sells;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface SellsMapper {
    @Insert("INSERT INTO sells (order_no, goods_id, count, total, customer_name, time) " +
            "VALUES (#{orderNo}, #{goodsId}, #{count}, #{total}, #{customerName}, #{time})")
    int add(Sells sells);

    @Select("SELECT sells.*, goods.name AS name " +
            "FROM sells " +
            "LEFT JOIN goods ON sells.goods_id = goods.id " + // 关联条件：sells的goods_id对应goods的id
            "ORDER BY sells.id DESC")
    List<Sells> selectAll(Sells sells);

@Update("update sells set goods_id=#{goodsId}, count=#{count}, total=#{total}, order_no=#{orderNo}, customer_name=#{customerName}, time=#{time}")
    void update(Sells sells);

@Delete("delete from sells where id=#{id}")
    void deleteById(Integer id);
}
