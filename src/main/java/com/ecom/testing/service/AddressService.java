package com.ecom.testing.service;

import com.ecom.testing.dto.AddressRequestDTO;
import com.ecom.testing.model.Address;

import java.util.Set;

public interface AddressService {

    public Address createAddress(AddressRequestDTO addressRequestDTO);

    public String deleteAddress(Long addressId);

    public Address updateAddress(AddressRequestDTO addressRequestDTO, Long addressId);

    public Set<Address> getAddresByCustomer();

    public Set<Address> getAllAddress();

}
