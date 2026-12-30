package com.secondhand.search.controller;

import com.secondhand.common.result.R;
import com.secondhand.search.dto.SearchGoodsDTO;
import com.secondhand.search.service.SearchService;
import com.secondhand.search.vo.SearchGoodsVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

    @GetMapping("/goods")
    public R<List<SearchGoodsVO>> searchGoods(SearchGoodsDTO searchGoodsDTO) {
        return R.ok(searchService.searchGoods(searchGoodsDTO));
    }
}