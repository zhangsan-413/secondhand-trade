package com.secondhand.goods.service.impl;

import com.secondhand.goods.dto.GoodsSaveDTO;
import com.secondhand.goods.dto.GoodsUpdateDTO;
import com.secondhand.goods.mapper.GoodsMapper;
import com.secondhand.goods.service.GoodsService;
import com.secondhand.goods.vo.GoodsVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GoodsServiceImpl implements GoodsService {

    @Autowired
    private GoodsMapper goodsMapper;

    @Override
    public void saveGoods(GoodsSaveDTO goodsSaveDTO) {
    }

    @Override
    public void updateGoods(GoodsUpdateDTO goodsUpdateDTO) {
    }

    @Override
    public GoodsVO getById(Long id) {
        return null;
    }
}