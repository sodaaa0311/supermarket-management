package com.example.controller;

import com.example.common.Result;
import com.example.entity.Category;
import com.example.entity.Sells;
import com.example.service.SellsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sells")
public class SellsController {
    @Resource
    SellsService sellsService;
    @PostMapping("/add")
    public Result add(@RequestBody Sells sells){
        sellsService.add(sells);
        return Result.success();
    }

    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "7") Integer pageSize,
                             Sells sells) {
        PageInfo<Sells> info = sellsService.selectPage(pageNum, pageSize, sells);
        return Result.success(info);
    }
    @PutMapping("/update")
    public Result update(@RequestBody Sells sells){
        sellsService.update(sells);
        return Result.success();
    }

    @DeleteMapping("/deleteById/{id}")
    public Result delete(@PathVariable Integer id){
        sellsService.delete(id);
        return Result.success();
    }
}
