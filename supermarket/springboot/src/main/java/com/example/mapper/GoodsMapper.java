package com.example.mapper;

import com.example.entity.Category;
import com.example.entity.Goods;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface GoodsMapper {
    @Insert("insert into goods (name, price, img, category_id, count) values (#{name}, #{price}, #{img}, #{categoryId}, #{count})")
    void insert(Goods goods);


    @Update("update goods set img=#{img}, name=#{name}, price=#{price}, category_id=#{categoryId}, supplier_id=#{supplierId}, count=#{count} where id=#{id}")
    void update(Goods goods);

    @Update("update goods set count=count+#{count} where id=#{goodsId}")
    void updateCount(@Param("goodsId") Integer goodsId, @Param("count") Integer count);


    List<Goods> selectAll(Goods goods);

    Goods selectById(@Param("id") Integer id);

    @Delete("delete from goods where id=#{id}")
    void deleteById(Integer id);
@Select("select id, name from goods")
    List<Goods> selectName();
}
