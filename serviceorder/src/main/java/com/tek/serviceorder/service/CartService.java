package com.tek.serviceorder.service;


import com.tek.serviceorder.dto.cart.CartRequest;
import com.tek.serviceorder.dto.cart.CartResponse;

import java.util.List;

public interface CartService {

    CartResponse addToCart(CartRequest request);

    List<CartResponse> getUserCart(Integer userId);

    void removeFromCart(Integer userId, String productId);

    void clearCart(Integer userId);
}
