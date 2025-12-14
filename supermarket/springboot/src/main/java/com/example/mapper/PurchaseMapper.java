package com.example.mapper;

import com.example.entity.Purchase;
import com.example.entity.Sells;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
//
public interface PurchaseMapper {
    @Insert("insert into purchase (goods_id,count, total, order_no, supplier_id, time) values (#{goodsId}, #{count}, #{total}, #{orderNo}, #{supplierId}, #{time})")
    void add(Purchase purchase);

    @Select("select purchase.*, goods.name AS name, supplier.name AS supplierName " +
            "from purchase " +
            "LEFT JOIN " +
            "goods " +
            "ON purchase.goods_id=goods.id " +
            "LEFT JOIN " +
            "supplier " +
            "ON purchase.supplier_id=supplier.id " +
            "order by purchase.id DESC ")
    List<Purchase> selectAll(Purchase purchase);

    @Update("update purchase set goods_id=#{goodsId}, count=#{count}, total=#{total}, order_no=#{orderNo}, supplier_id=#{supplierId}, time=#{time}")
    void update(Purchase purchase);

    @Delete("delete from purchase where id=#{id}")
    void deleteById(Integer id);
}
