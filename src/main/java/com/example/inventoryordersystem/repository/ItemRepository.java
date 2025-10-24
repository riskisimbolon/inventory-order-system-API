package com.example.inventoryordersystem.repository;

import com.example.inventoryordersystem.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
