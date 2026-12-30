package com.secondhand.search.service.impl;

import com.secondhand.search.dto.SearchGoodsDTO;
import com.secondhand.search.service.SearchService;
import com.secondhand.search.vo.SearchGoodsVO;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class SearchServiceImpl implements SearchService {

    @Override
    public List<SearchGoodsVO> searchGoods(SearchGoodsDTO searchGoodsDTO) {
        return Collections.emptyList();
    }
}