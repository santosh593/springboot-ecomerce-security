package com.ecom.testing.controller;

import com.ecom.testing.dto.AddressRequestDTO;
import com.ecom.testing.model.Address;
import com.ecom.testing.service.AddressServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("api")
public class AddressController {

    @Autowired
    private AddressServiceImpl addressService;

    @PostMapping("customer/address")
    public ResponseEntity<Address> createAddress(@RequestBody AddressRequestDTO addressRequestDTO){
       Address response = addressService.createAddress(addressRequestDTO);
       return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("all/address")
    public ResponseEntity<Set<Address>> getAllAddress(){
        Set<Address> response = addressService.getAllAddress();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("customer/address")
    public ResponseEntity<Set<Address>> getAddressByCustomer(){
        Set<Address> response = addressService.getAddresByCustomer();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("customer/address/{customerId}")
    public ResponseEntity<String> addressDelete(@PathVariable Long customerId){
        String response = addressService.deleteAddress(customerId);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("customer/address/{customerId}")
    public ResponseEntity<Address> addressDelete(@RequestBody AddressRequestDTO addressRequestDTO, @PathVariable Long customerId){
        Address response = addressService.updateAddress(addressRequestDTO,customerId);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
