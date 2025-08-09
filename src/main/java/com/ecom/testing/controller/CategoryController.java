package com.ecom.testing.controller;

import com.ecom.testing.dto.CategoryRequestDTO;
import com.ecom.testing.model.Category;
import com.ecom.testing.service.CategoryServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/category")
public class CategoryController {

    private final CategoryServiceImpl categoryService;
    CategoryController(CategoryServiceImpl categoryService){
        this.categoryService=categoryService;
    }

    @PostMapping("create")
    public ResponseEntity<Category> createCategory(@RequestBody CategoryRequestDTO categoryRequestDTO){
        Category saveCategory = categoryService.saveCategory(categoryRequestDTO);
        return new ResponseEntity<>(saveCategory,HttpStatus.CREATED);
    }

    @GetMapping("list")
    public ResponseEntity<List<Category>> getAllCategory(){
        return new ResponseEntity<>(categoryService.getAllCategory(),HttpStatus.OK);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Category> deleteCategory(@PathVariable Long id){
         Category categoryResponse =  categoryService.deleteCategory(id);
         return new ResponseEntity<>(categoryResponse,HttpStatus.OK);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<Category> updateCategory(@RequestBody CategoryRequestDTO categoryRequestDTO, @PathVariable Long id){
       Category categoryResponse = categoryService.updateCategory(categoryRequestDTO,id);
        return new ResponseEntity<>(categoryResponse,HttpStatus.OK);
    }

}
