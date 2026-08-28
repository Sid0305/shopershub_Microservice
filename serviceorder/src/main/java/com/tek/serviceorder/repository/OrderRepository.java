package com.tek.serviceorder.repository;

import com.tek.serviceorder.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, String> {

    List<Order> findByUserId(Integer userId);

    List<Order> findByOrderStatus(String orderStatus);

    Optional<Order> findByPaymentId(String paymentId);

    Optional<Order> findByOrderId(String orderId);
}
