package com.secondhand.search.service;

import com.secondhand.search.dto.SearchGoodsDTO;
import com.secondhand.search.vo.SearchGoodsVO;

import java.util.List;

public interface SearchService {

    List<SearchGoodsVO> searchGoods(SearchGoodsDTO searchGoodsDTO);
}