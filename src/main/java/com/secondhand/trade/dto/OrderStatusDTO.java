package com.secondhand.trade.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderStatusDTO {

    @NotNull(message = "订单id不能为空")
    private Long orderId;

    @NotBlank(message = "订单状态不能为空")
    private String orderStatus;
}