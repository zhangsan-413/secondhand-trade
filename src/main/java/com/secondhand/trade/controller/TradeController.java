package com.secondhand.trade.controller;

import com.secondhand.common.result.R;
import com.secondhand.trade.dto.CollectDTO;
import com.secondhand.trade.dto.OrderCreateDTO;
import com.secondhand.trade.dto.OrderStatusDTO;
import com.secondhand.trade.service.CollectService;
import com.secondhand.trade.service.OrderService;
import com.secondhand.trade.vo.OrderVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/trade")
public class TradeController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private CollectService collectService;

    @PostMapping("/order")
    public R<Void> createOrder(@RequestBody OrderCreateDTO orderCreateDTO) {
        orderService.createOrder(orderCreateDTO);
        return R.ok();
    }

    @PutMapping("/order/status")
    public R<Void> updateStatus(@RequestBody OrderStatusDTO orderStatusDTO) {
        orderService.updateStatus(orderStatusDTO);
        return R.ok();
    }

    @GetMapping("/order/{id}")
    public R<OrderVO> getById(@PathVariable Long id) {
        return R.ok(orderService.getById(id));
    }

    @PostMapping("/collect")
    public R<Void> addCollect(@RequestBody CollectDTO collectDTO) {
        collectService.addCollect(collectDTO);
        return R.ok();
    }

    @DeleteMapping("/collect/{id}")
    public R<Void> cancelCollect(@PathVariable Long id) {
        collectService.cancelCollect(id);
        return R.ok();
    }
}