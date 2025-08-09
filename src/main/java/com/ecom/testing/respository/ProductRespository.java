package com.ecom.testing.respository;

import com.ecom.testing.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRespository extends JpaRepository<Product, Long> ,
        JpaSpecificationExecutor<Product> {
    Product findBySku(String sku);
}
