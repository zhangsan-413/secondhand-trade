package com.secondhand.goods.service;

import com.secondhand.goods.dto.CategoryDTO;
import com.secondhand.goods.vo.CategoryVO;

import java.util.List;

public interface CategoryService {

    void saveCategory(CategoryDTO categoryDTO);

    void updateCategory(CategoryDTO categoryDTO);

    List<CategoryVO> listAll();
}