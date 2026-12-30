package com.secondhand.goods.controller;

import com.secondhand.common.result.R;
import com.secondhand.goods.dto.GoodsSaveDTO;
import com.secondhand.goods.dto.GoodsUpdateDTO;
import com.secondhand.goods.service.GoodsService;
import com.secondhand.goods.vo.GoodsVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/goods")
public class GoodsController {

    @Autowired
    private GoodsService goodsService;

    @PostMapping
    public R<Void> save(@RequestBody GoodsSaveDTO goodsSaveDTO) {
        goodsService.saveGoods(goodsSaveDTO);
        return R.ok();
    }

    @PutMapping
    public R<Void> update(@RequestBody GoodsUpdateDTO goodsUpdateDTO) {
        goodsService.updateGoods(goodsUpdateDTO);
        return R.ok();
    }

    @GetMapping("/{id}")
    public R<GoodsVO> getById(@PathVariable Long id) {
        return R.ok(goodsService.getById(id));
    }
}