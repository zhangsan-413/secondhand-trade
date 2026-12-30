package com.secondhand.trade.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderVO {

    private Long id;

    private Long userId;

    private Long goodsId;

    private String orderStatus;

    private LocalDateTime createTime;
}