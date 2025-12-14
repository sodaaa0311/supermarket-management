package com.example.controller;

import com.example.common.Result;
import com.example.entity.Category;
import com.example.entity.Goods;
import com.example.service.GoodsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/goods")
public class GoodsController {

    @Resource
    private GoodsService goodsService;

    @PostMapping("/add")
    public Result add(@RequestBody Goods goods) {
        goodsService.add(goods);
        return Result.success();
    }
    @PutMapping("/update")
    public Result update(@RequestBody Goods goods) {
        goodsService.update(goods);
        return Result.success();
    }

    @GetMapping("/selectPage")
    public Result select(@RequestParam Integer pageNum,
                         @RequestParam Integer pageSize,
                         Goods goods){
        PageInfo<Goods> goodsPageInfo=goodsService.select(pageNum,pageSize,goods);
        return Result.success(goodsPageInfo);
    }
    @DeleteMapping("/deleteById/{id}")
    public Result delete(@PathVariable Integer id){
        goodsService.delete(id);
        return Result.success();
    }

    @GetMapping("/selectAll")
    public Result selectAll(@RequestBody Goods goods){
        List<Goods>list=goodsService.selectAll(goods);
        return Result.success(list);
    }

    @GetMapping("/selectName")
    public Result selectName() {
        List<Goods> goodsList = goodsService.selectName();
        return Result.success(goodsList); // 复用原有Result格式，返回code=200+数据
    }


}
