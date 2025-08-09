package com.ecom.testing.service;

import com.ecom.testing.dto.AddressRequestDTO;
import com.ecom.testing.model.Address;
import com.ecom.testing.model.Customer;
import com.ecom.testing.respository.AddressRepository;
import com.ecom.testing.respository.CustomerRepository;
import com.ecom.testing.utils.Auth;
import org.apache.coyote.BadRequestException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AddressServiceImpl implements AddressService{

    @Autowired
    private Auth auth;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public Address createAddress(AddressRequestDTO addressRequestDTO) {
        Customer customer = customerRepository.findById(auth.loggedInUserId()).orElseThrow(() -> new RuntimeException("customer is not valid"));
        Address address = modelMapper.map(addressRequestDTO, Address.class);
        address.setCustomer(customer);
        try {
            return addressRepository.save(address);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String deleteAddress(Long addressId) {
        addressRepository.findById(addressId)
               .orElseThrow(()->new RuntimeException("Address Id does not exist"));
       try {
           addressRepository.deleteById(addressId);
           return "address deleted successfully";
       } catch (RuntimeException e) {
           throw new RuntimeException(e);
       }
    }

    @Override
    public Address updateAddress(AddressRequestDTO addressRequestDTO,Long addressId) {
      return addressRepository.findById(addressId).map(address->{
              modelMapper.map(addressRequestDTO,address);
          try {
              return addressRepository.save(address);
          } catch (DataIntegrityViolationException e) {
              try {
                  throw new BadRequestException("Invalid address data: " + e.getMostSpecificCause().getMessage());
              } catch (BadRequestException ex) {
                  throw new RuntimeException(ex);
              }
          } catch (Exception e) {
              throw new RuntimeException("Error while saving address: " + e.getMessage());
          }
      }).orElseThrow(()->new RuntimeException("Address Id does not exist"));


    }

    @Override
    public Set<Address> getAddresByCustomer() {
        Customer customer = customerRepository.findById(auth.loggedInUserId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        Set<Address> addresses = customer.getAddresses();
        return addresses;
    }

    @Override
    public Set<Address> getAllAddress() {
        return (Set<Address>) addressRepository.findAll();
    }



}
