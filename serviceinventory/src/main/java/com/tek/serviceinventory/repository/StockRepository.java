package com.tek.serviceinventory.repository;

import com.tek.serviceinventory.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface StockRepository extends JpaRepository<Stock, Integer> {

    Optional<Stock> findByProductId(String productId);
}