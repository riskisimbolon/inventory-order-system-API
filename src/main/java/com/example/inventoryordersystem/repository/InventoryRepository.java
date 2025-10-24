package com.example.inventoryordersystem.repository;

import com.example.inventoryordersystem.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}
