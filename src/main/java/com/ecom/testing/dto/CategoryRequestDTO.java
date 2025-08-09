package com.ecom.testing.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CategoryRequestDTO {

    @NotBlank(message = "category name is required field")
    @Size(min=4,max = 100, message = "category name should be greater then 4 character")
    private String categoryName;

    @NotBlank(message = "category name is required field")
    private String Status;
}
