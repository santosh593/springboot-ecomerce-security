package com.ecom.testing.controller;

import com.ecom.testing.dto.ProductRequestDTO;
import com.ecom.testing.dto.ProductResponseDTO;
import com.ecom.testing.model.Product;
import com.ecom.testing.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/product/")
public class ProductController {

    private final ProductService productService;
    ProductController(ProductService productService){
        this.productService = productService;
    }

    @PostMapping("/create/{categoryId}")
    public ResponseEntity<Product> createProduct(@Valid
            @RequestPart ProductRequestDTO productRequestDTO,
            @RequestPart("file") MultipartFile imageFile,
            @PathVariable Long categoryId
    ){
        return new ResponseEntity<>(productService.saveProduct(productRequestDTO,imageFile,categoryId), HttpStatus.CREATED);
    }

    @GetMapping("/category")
    public ResponseEntity<ProductResponseDTO> getProduct(
            @RequestParam(required = false) Long catId,
            @RequestParam(defaultValue = "0",required = false) int pageNumber,
            @RequestParam(defaultValue = "10" ,required = false) int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String size
            ){
        return new ResponseEntity<>(productService.productListByCategory(catId,pageNumber,pageSize,name,minPrice,maxPrice,color,size),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{categoryId}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long categoryId){
        return new ResponseEntity<>(productService.deleteProduct(categoryId),HttpStatus.OK);
    }
}
