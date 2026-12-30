package com.secondhand.search.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SearchGoodsVO {

    private Long id;

    private String title;

    private String description;

    private BigDecimal price;
}