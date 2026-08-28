package com.tek.serviceorder.repository;

import com.tek.serviceorder.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, String> {

    List<Cart> findByUserId(Integer userId);

    Optional<Cart> findByUserIdAndProductId(Integer userId, String productId);

    void deleteByUserId(Integer userId);
}
