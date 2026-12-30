package com.secondhand.goods.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class GoodsUpdateDTO {

    @NotNull(message = "商品id不能为空")
    private Long id;

    private String title;

    private String description;

    private BigDecimal price;

    private Integer status;
}