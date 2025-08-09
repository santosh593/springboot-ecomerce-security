package com.ecom.testing.dto;

import com.ecom.testing.model.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryResponseDTO {

    private Long id;

    private String CategoryName;

    private List<Product> products;
}
