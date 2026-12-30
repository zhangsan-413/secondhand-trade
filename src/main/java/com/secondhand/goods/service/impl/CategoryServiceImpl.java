package com.secondhand.goods.service.impl;

import com.secondhand.goods.dto.CategoryDTO;
import com.secondhand.goods.mapper.CategoryMapper;
import com.secondhand.goods.service.CategoryService;
import com.secondhand.goods.vo.CategoryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public void saveCategory(CategoryDTO categoryDTO) {
    }

    @Override
    public void updateCategory(CategoryDTO categoryDTO) {
    }

    @Override
    public List<CategoryVO> listAll() {
        return null;
    }
}