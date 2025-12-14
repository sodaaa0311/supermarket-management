package com.example.controller;

import com.example.common.Result;
import com.example.entity.Purchase;
import com.example.entity.Sells;
import com.example.service.PurchaseService;
import com.example.service.SellsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {
    @Resource
    PurchaseService purchaseService;

    @PostMapping("/add")
    public Result add(@RequestBody Purchase purchase) {
        purchaseService.add(purchase);
        return Result.success();
    }

    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "7") Integer pageSize,
                             Purchase purchase) {
        PageInfo<Purchase> info = purchaseService.selectPage(pageNum, pageSize, purchase);
        return Result.success(info);
    }

    @PutMapping("/update")
    public Result update(@RequestBody Purchase purchase) {
        purchaseService.update(purchase);
        return Result.success();
    }

    @DeleteMapping("/deleteById/{id}")
    public Result delete(@PathVariable Integer id) {
        purchaseService.delete(id);
        return Result.success();
    }
}
