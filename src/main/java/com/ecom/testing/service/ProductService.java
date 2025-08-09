package com.ecom.testing.service;

import com.ecom.testing.dto.ProductRequestDTO;
import com.ecom.testing.dto.ProductResponseDTO;
import com.ecom.testing.model.Product;
import org.springframework.web.multipart.MultipartFile;

public interface ProductService {

     public Product saveProduct(ProductRequestDTO productRequestDTO, MultipartFile imageFile,Long categoryId);

     public ProductResponseDTO productListByCategory(Long catId, Integer page, Integer pageSize,String name,Double minPrice,Double maxPrice,String color,String size);

     public String deleteProduct(Long id);

     public Product updateProduct(Long id, ProductRequestDTO productRequestDTO, MultipartFile imageFile);
}
