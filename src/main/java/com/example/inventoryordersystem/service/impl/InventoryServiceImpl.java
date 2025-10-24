package com.example.inventoryordersystem.service.impl;


import com.example.inventoryordersystem.entity.Inventory;
import com.example.inventoryordersystem.repository.InventoryRepository;
import com.example.inventoryordersystem.service.InventoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryServiceImpl(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    @Override
    public Optional<Inventory> getInventoryById(Long id) {
        return inventoryRepository.findById(id);
    }

    @Override
    public Inventory saveInventory(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    @Override
    public Inventory updateInventory(Long id, Inventory inventory) {
        return inventoryRepository.findById(id)
                .map(existing -> {
                    existing.setItem(inventory.getItem());
                    existing.setQuantity(inventory.getQuantity());
                    existing.setNote(inventory.getNote());
                    return inventoryRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Inventory not found with id: " + id));
    }

    @Override
    public void deleteInventory(Long id) {
        inventoryRepository.deleteById(id);
    }
}