package com.example.inventoryordersystem.repository;

import com.example.inventoryordersystem.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
