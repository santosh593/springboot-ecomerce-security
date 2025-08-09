package com.ecom.testing.dto;

import com.ecom.testing.model.Status;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestDTO {

    @NotBlank(message = "Name field is required")
    @Size(min = 4, message = "name field should be more then 4 Character")
    private String name;

    @NotBlank(message = "Name field is required")
    @Size(min = 4, message = "name field should be more then 4 Character")
    private String sku;

    @NotBlank(message="product price is required field")
    @Positive(message = "price should be positive number")
    private Float price;

    private String categoryName;

    @NotNull(message = "Product image is required")
    private String image;

    @NotBlank(message="product stock is required field")
    @Min(value=0, message="product stock should be 0 or greater than zero")
    private Integer stock;

    private Status status;
}
