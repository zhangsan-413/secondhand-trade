package com.secondhand.trade.service;

import com.secondhand.trade.dto.CollectDTO;

public interface CollectService {

    void addCollect(CollectDTO collectDTO);

    void cancelCollect(Long id);
}