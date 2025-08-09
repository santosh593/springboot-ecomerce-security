package com.ecom.testing.service;

import com.ecom.testing.dto.CategoryRequestDTO;
import com.ecom.testing.expection.APIException;
import com.ecom.testing.expection.ResourceNotFoundException;
import com.ecom.testing.model.Category;
import com.ecom.testing.model.Status;
import com.ecom.testing.respository.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepository categoryRepository;
    CategoryServiceImpl(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category saveCategory(CategoryRequestDTO categoryRequestDTO) {
        Optional.ofNullable(categoryRepository.findByCategoryName(categoryRequestDTO.getCategoryName()))
                .ifPresent(existingCategory -> {
                    throw new RuntimeException("Category already exists");
                });
       Category category = new Category();
       category.setCategoryName(categoryRequestDTO.getCategoryName());
       category.setStatus(Status.valueOf(categoryRequestDTO.getStatus()));
       return categoryRepository.save(category);
    }

    @Override
    public List<Category> getAllCategory() {
        List<Category> catData = categoryRepository.findAll();
        catData.stream().findAny().orElseThrow(()->
            new APIException("No category Data found")
        );
        return catData;
    }

    @Override
    public Category deleteCategory(Long id) {
        Category categoryData = categoryRepository.findById(id)
                .stream().findAny()
                .orElseThrow(()->new ResourceNotFoundException("Category","CategoryId",id));
         categoryRepository.delete(categoryData);
        return categoryData;
    }

    @Override
    public Category updateCategory(CategoryRequestDTO categoryRequestDTO, Long id) {
        Category categoryData = categoryRepository.findById(id)
                .stream().findAny()
                .orElseThrow(()->new ResourceNotFoundException("Category","CategoryId",id));
        categoryData.setCategoryName(categoryRequestDTO.getCategoryName());
        categoryData.setStatus(Status.valueOf(categoryRequestDTO.getStatus()));
        return categoryRepository.save(categoryData);
    }
}
