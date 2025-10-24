package com.example.inventoryordersystem.service;

import com.example.inventoryordersystem.entity.Inventory;

import java.util.List;
import java.util.Optional;

public interface InventoryService {
    List<Inventory> getAllInventory();
    Optional<Inventory> getInventoryById(Long id);
    Inventory saveInventory(Inventory inventory);
    Inventory updateInventory(Long id, Inventory inventory);
    void deleteInventory(Long id);
}
