package com.ecom.testing.service;

import com.ecom.testing.dto.CategoryRequestDTO;
import com.ecom.testing.model.Category;

import java.util.List;

public interface CategoryService {

    public Category saveCategory(CategoryRequestDTO categoryRequestDTO);

    public List<Category> getAllCategory();

    public Category deleteCategory(Long id);

    public Category updateCategory(CategoryRequestDTO categoryRequestDTO,Long id);

}
