package com.ecom.testing.service;

import com.ecom.testing.dto.ProductRequestDTO;
import com.ecom.testing.dto.ProductResponseDTO;
import com.ecom.testing.expection.APIException;
import com.ecom.testing.expection.ResourceNotFoundException;
import com.ecom.testing.model.Category;
import com.ecom.testing.model.Product;
import com.ecom.testing.respository.CategoryRepository;
import com.ecom.testing.respository.ProductRespository;
import com.ecom.testing.respository.ProductSpecfication;
import org.modelmapper.ModelMapper;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService
{
    private final ProductRespository productRespository;
    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;
    private static final String UPLOAD_DIR = "image_upload";
    private static final String BASE_URL = "http://localhost:8080/images/";

    ProductServiceImpl(
            ModelMapper modelMapper,
            CategoryRepository categoryRepository,
            ProductRespository productRespository
    ){
        this.modelMapper= modelMapper;
        this.categoryRepository= categoryRepository;
        this.productRespository= productRespository;
    }

    @Override
    public Product saveProduct(ProductRequestDTO productRequestDTO, MultipartFile imageFile,Long categoryId) {
        Optional<Product> existingProduct = Optional.ofNullable(productRespository.findBySku(productRequestDTO.getSku()));
        if (existingProduct.isPresent()) {
            throw new ResourceNotFoundException("product","SKU", productRequestDTO.getSku());
        }
        Category category = categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category", "categoryId", categoryId));
        try {
            // Save image to disk
            String fileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();
            Path imagePath = Paths.get(UPLOAD_DIR, fileName);
            Files.createDirectories(imagePath.getParent());
            Files.write(imagePath, imageFile.getBytes());
            Product productData = modelMapper.map(productRequestDTO,Product.class);
            productData.setImage(fileName);
            productData.setCategory(category);
            return productRespository.save(productData);
        } catch (IOException ex) {
            throw new APIException("Error while saving product: " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            throw new APIException("Invalid status value: " + productRequestDTO.getStatus()+" :"+ex);
        } catch (DataAccessException ex) {
            throw new APIException("Database error while saving product: "+ex);
        } catch (Exception ex) {
            throw new APIException("Unexpected error while creating product: "+ex);
        }
    }

    @Override
    public ProductResponseDTO productListByCategory(Long catId, Integer page, Integer pageSize, String name,Double minPrice,Double maxPrice,String color,String size) {
        Pageable pageable = PageRequest.of(page, pageSize);
        Specification<Product> spec = getFilter(catId,name,minPrice,maxPrice,color,size);
        Page<Product> pageProducts = productRespository.findAll(spec,pageable);
        List<Product> productList = pageProducts.getContent();
        List<ProductRequestDTO> productDTO = productList.stream().map(
                productData-> {
                    ProductRequestDTO data =  modelMapper.map(productData,ProductRequestDTO.class);
                    data.setImage(BASE_URL+productData.getImage());
                    String categoryName = productData.getCategory().getCategoryName();
                    data.setCategoryName(categoryName);
                return data;
                }).toList();
        ProductResponseDTO productResponse = new ProductResponseDTO();
        productResponse.setContent(productDTO);
        productResponse.setPageNumber(pageProducts.getNumber());
        productResponse.setPageSize(pageProducts.getSize());
        productResponse.setTotalElements(pageProducts.getTotalElements());
        productResponse.setTotalPages(pageProducts.getTotalPages());
        productResponse.setLastPage(pageProducts.isLast());
        return productResponse;
    }

    private Specification<Product> getFilter(Long catId,String name,Double minPrice,Double maxPrice,String color,String size)
    {
        Specification<Product> spec = Specification.where(null);
        if(name!=null){
            spec = spec.and(ProductSpecfication.hasName(name));
        }
        if(minPrice != null && maxPrice !=null){
            spec = spec.and(ProductSpecfication.hasPriceBetween(minPrice,maxPrice));
        }
        if(color!=null){
            spec = spec.and(ProductSpecfication.hasColor(color));
        }
        if(size!=null){
            spec = spec.and(ProductSpecfication.hasSize(size));
        }
        if(catId!=null){
            spec = spec.and(ProductSpecfication.hasCategoryId(catId));
        }
        return spec;
    }

    @Override
    public String deleteProduct(Long id) {
        Product productDataFromDB = productRespository.findById(id).orElseThrow(()->new ResourceNotFoundException("Product","productId",id));
        try{
            productRespository.delete(productDataFromDB);
            return "Product data Deleted successfully";
        } catch (Exception e) {
            throw new APIException(e.getMessage());
        }
    }

    @Override
    public Product updateProduct(Long id, ProductRequestDTO productRequestDTO, MultipartFile imageFile) {
        return null;
    }
}
