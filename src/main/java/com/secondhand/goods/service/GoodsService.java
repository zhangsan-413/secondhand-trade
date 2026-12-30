package com.secondhand.goods.service;

import com.secondhand.goods.dto.GoodsSaveDTO;
import com.secondhand.goods.dto.GoodsUpdateDTO;
import com.secondhand.goods.vo.GoodsVO;

public interface GoodsService {

    void saveGoods(GoodsSaveDTO goodsSaveDTO);

    void updateGoods(GoodsUpdateDTO goodsUpdateDTO);

    GoodsVO getById(Long id);
}