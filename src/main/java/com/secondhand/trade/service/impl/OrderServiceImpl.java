package com.secondhand.trade.service.impl;

import com.secondhand.trade.dto.OrderCreateDTO;
import com.secondhand.trade.dto.OrderStatusDTO;
import com.secondhand.trade.mapper.OrderMapper;
import com.secondhand.trade.service.OrderService;
import com.secondhand.trade.vo.OrderVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Override
    public void createOrder(OrderCreateDTO orderCreateDTO) {
    }

    @Override
    public void updateStatus(OrderStatusDTO orderStatusDTO) {
    }

    @Override
    public OrderVO getById(Long id) {
        return null;
    }
}