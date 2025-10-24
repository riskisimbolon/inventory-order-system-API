package com.example.inventoryordersystem.service;


import com.example.inventoryordersystem.entity.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ItemService {
    Page<Item> getAll(Pageable pageable);
    Optional<Item> getById(Long id);
    Item save(Item item);
    Item update(Long id, Item item);
    void delete(Long id);
}
