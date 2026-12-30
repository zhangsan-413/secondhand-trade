package com.secondhand.trade.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderCreateDTO {

    @NotNull(message = "商品id不能为空")
    private Long goodsId;
}