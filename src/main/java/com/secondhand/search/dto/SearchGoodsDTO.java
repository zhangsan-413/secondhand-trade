package com.secondhand.search.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SearchGoodsDTO {

    private String keyword;

    private Long categoryId;

    private BigDecimal minPrice;

    private BigDecimal maxPrice;

    private Integer pageNum;

    private Integer pageSize;
}