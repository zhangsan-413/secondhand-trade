package com.secondhand.trade.service;

import com.secondhand.trade.dto.OrderCreateDTO;
import com.secondhand.trade.dto.OrderStatusDTO;
import com.secondhand.trade.vo.OrderVO;

public interface OrderService {

    void createOrder(OrderCreateDTO orderCreateDTO);

    void updateStatus(OrderStatusDTO orderStatusDTO);

    OrderVO getById(Long id);
}