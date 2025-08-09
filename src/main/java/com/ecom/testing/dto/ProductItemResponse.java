package com.ecom.testing.dto;

import com.ecom.testing.model.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductItemResponse {

    private String name;

    private String sku;

    private String imageUrl;

    private String categoryName;

    private Float price;

    private Integer qty;

    private Integer stock;

    private Status status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long sellerId;


}
