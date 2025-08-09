package com.ecom.testing.dto;

import com.ecom.testing.model.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequestDTO {
    private String firstName;
    private String lastName;
    private String email;
    private String userName;
    private String password;
    private Status status;
    private Set<String> roles;
}
