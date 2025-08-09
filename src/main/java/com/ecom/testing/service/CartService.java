package com.ecom.testing.service;

import com.ecom.testing.dto.CartRequestDTO;
import com.ecom.testing.dto.CartResponseDTO;
import com.ecom.testing.dto.CartUpdateRequestDTO;

public interface CartService {

    public CartResponseDTO addToCart(CartRequestDTO cartRequestDTO);

    public String deleteCartById(Long cartItemId);

    public String deleteAllItem(Long cartId);

    public String updateCart(CartUpdateRequestDTO cartUpdateRequestDTO);

    public CartResponseDTO getCart();

    String updateAddressInCart(Long addressId);
}
