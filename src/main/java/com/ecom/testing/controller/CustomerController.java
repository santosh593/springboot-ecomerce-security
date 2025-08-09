package com.ecom.testing.controller;

import com.ecom.testing.dto.CustomerResponseDTO;
import com.ecom.testing.service.CustomerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;

@RestController
@RequestMapping("api/customer")
public class CustomerController {

    @Autowired
    private CustomerServiceImpl customerService;

    @GetMapping("list")
    public CustomerResponseDTO getAllCustomer(
            @RequestParam(name="username", required=false) String username,
            @RequestParam(name="email", required=false) String email,
            @RequestParam(name="startDate", required=false) LocalDateTime startDate,
            @RequestParam(name="endDate", required=false) LocalDateTime endDate,
            @RequestParam(name="status", required=false) String status,
            @RequestParam(name="page", defaultValue = "0", required=false) Integer page,
            @RequestParam(name="pageSize",defaultValue = "10", required=false) Integer pageSize
    ){
         return customerService.getAllCustomer(username,email,startDate,endDate,status, page,pageSize);
    }
}
