package com.secondhand.trade.service.impl;

import com.secondhand.trade.dto.CollectDTO;
import com.secondhand.trade.mapper.CollectMapper;
import com.secondhand.trade.service.CollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CollectServiceImpl implements CollectService {

    @Autowired
    private CollectMapper collectMapper;

    @Override
    public void addCollect(CollectDTO collectDTO) {
    }

    @Override
    public void cancelCollect(Long id) {
    }
}