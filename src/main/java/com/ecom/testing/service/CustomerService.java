package com.ecom.testing.service;

import com.ecom.testing.dto.CustomerRequestDTO;
import com.ecom.testing.dto.CustomerResponseDTO;
import com.ecom.testing.dto.LoginDTO;
import com.ecom.testing.dto.LoginResponseDTO;
import com.ecom.testing.model.Customer;

import java.time.LocalDateTime;

public interface CustomerService {

    public CustomerResponseDTO register(CustomerRequestDTO customerRequestDTO);

    public LoginResponseDTO login(LoginDTO loginDTO);

    public CustomerResponseDTO getAllCustomer(String username, String email, LocalDateTime startDate,LocalDateTime endDate,String status,Integer page,Integer pageSize);

    public Customer deleteCustomer(Long id);

    public Customer updateCustomer(CustomerRequestDTO customerRequestDTO,Long id);
}
