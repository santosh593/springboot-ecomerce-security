package com.ecom.testing.controller;

import com.ecom.testing.dto.CustomerRequestDTO;
import com.ecom.testing.dto.CustomerResponseDTO;
import com.ecom.testing.dto.LoginDTO;
import com.ecom.testing.dto.LoginResponseDTO;
import com.ecom.testing.model.Customer;
import com.ecom.testing.model.Roles;
import com.ecom.testing.respository.CustomerRepository;
import com.ecom.testing.service.CustomerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/public/customer")
public class AuthController {
    @Autowired
    private CustomerServiceImpl customerService;

    @Autowired
    private CustomerRepository customerRepository;

    @PostMapping("/register")
    public ResponseEntity<CustomerResponseDTO> register(@RequestBody CustomerRequestDTO customerRequestDTO){
       CustomerResponseDTO customerData = customerService.register(customerRequestDTO);
       return new ResponseEntity<>(customerData, HttpStatus.CREATED);
    }

    @PostMapping("login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginDTO loginDTO){
        LoginResponseDTO loginresponse = customerService.login(loginDTO);
        return new ResponseEntity<>(loginresponse,HttpStatus.OK);
    }

    @GetMapping("testing/{customerId}")
    public void Testing(@PathVariable Long customerId){
        Optional<Customer> customerData = customerRepository.findById(customerId);
        if (customerData.isPresent()) {
            Set<Roles> roles = customerData.get().getRoles();
            // You can now use `roles` here
        }
        //System.out.println(customer);
    }
}
