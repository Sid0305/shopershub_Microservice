package com.tek.serviceorder.controller;


import com.tek.serviceorder.commons.CommonResponse;
import com.tek.serviceorder.dto.cart.CartRequest;
import com.tek.serviceorder.service.CartService;
import com.tek.serviceorder.utility.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cart")
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity<CommonResponse> addToCart(
            @RequestBody CartRequest request) {

        return ResponseUtil.getCreatedResponse(
                cartService.addToCart(request)
        );
    }

    @GetMapping("/{userId}")
    public ResponseEntity<CommonResponse> getCart(
            @PathVariable Integer userId) {

        return ResponseUtil.getOkResponse(
                cartService.getUserCart(userId)
        );
    }

    @DeleteMapping
    public ResponseEntity<CommonResponse> removeItem(
            @RequestParam Integer userId,
            @RequestParam String productId) {

        cartService.removeFromCart(userId, productId);
        return ResponseUtil.getOkResponse("Item removed");
    }

    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<CommonResponse> clearCart(
            @PathVariable Integer userId) {

        cartService.clearCart(userId);
        return ResponseUtil.getOkResponse("Cart cleared");
    }
}
