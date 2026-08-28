package com.tek.serviceorder.service.impl;


import com.tek.serviceorder.dto.UserResponse;
import com.tek.serviceorder.dto.cart.CartRequest;
import com.tek.serviceorder.dto.cart.CartResponse;
import com.tek.serviceorder.entity.Cart;
import com.tek.serviceorder.feignclient.ProductFeignClient;
import com.tek.serviceorder.feignclient.UserFeignClient;
import com.tek.serviceorder.repository.CartRepository;
import com.tek.serviceorder.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final UserFeignClient userFeignClient;
    private final ProductFeignClient productFeignClient;

    @Override
    public CartResponse addToCart(CartRequest request) {

        Cart cart = cartRepository
                .findByUserIdAndProductId(request.getUserId(), request.getProductId())
                .orElse(new Cart());

        if (cart.getCartId() == null) {
            cart.setCartId(UUID.randomUUID().toString());
            UserResponse userById = userFeignClient.getUserById(request.getUserId());
            cart.setUserId(userById.getUserId());
            cart.setProductId(productFeignClient.getProductByProductId(request.getProductId()));
        }

        cart.setQuantity(
                (cart.getQuantity() == null ? 0 : cart.getQuantity())
                        + request.getQuantity()
        );


        Cart saved = cartRepository.save(cart);

        CartResponse response = new CartResponse();
        BeanUtils.copyProperties(saved, response);

        return response;
    }

    @Override
    public List<CartResponse> getUserCart(Integer userId) {

        return cartRepository.findByUserId(userId)
                .stream()
                .map(cart -> {
                    CartResponse response = new CartResponse();
                    BeanUtils.copyProperties(cart, response);
                    return response;
                })
                .collect(Collectors.toList());
    }

    @Override
    public void removeFromCart(Integer userId, String productId) {

        cartRepository.findByUserIdAndProductId(userId, productId)
                .ifPresent(cartRepository::delete);
    }

    @Override
    public void clearCart(Integer userId) {
        cartRepository.deleteByUserId(userId);
    }
}
