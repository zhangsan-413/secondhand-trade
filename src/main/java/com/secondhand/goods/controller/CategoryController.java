package com.secondhand.goods.controller;

import com.secondhand.common.result.R;
import com.secondhand.goods.dto.CategoryDTO;
import com.secondhand.goods.service.CategoryService;
import com.secondhand.goods.vo.CategoryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public R<Void> save(@RequestBody CategoryDTO categoryDTO) {
        categoryService.saveCategory(categoryDTO);
        return R.ok();
    }

    @PutMapping
    public R<Void> update(@RequestBody CategoryDTO categoryDTO) {
        categoryService.updateCategory(categoryDTO);
        return R.ok();
    }

    @GetMapping("/list")
    public R<List<CategoryVO>> listAll() {
        return R.ok(categoryService.listAll());
    }
}