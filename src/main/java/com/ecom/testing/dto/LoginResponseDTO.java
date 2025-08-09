package com.ecom.testing.dto;

import com.ecom.testing.model.Roles;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDTO {

    private String userName;
    private String token;
    private Set<Roles> roles;

}
