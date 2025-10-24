package com.example.inventoryordersystem.service.impl;

import com.example.inventoryordersystem.entity.Item;
import com.example.inventoryordersystem.repository.ItemRepository;
import com.example.inventoryordersystem.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    @Override
    public Page<Item> getAll(Pageable pageable) {
        return itemRepository.findAll(pageable);
    }

    @Override
    public Optional<Item> getById(Long id) {
        return itemRepository.findById(id);
    }

    @Override
    public Item save(Item item) {
        return itemRepository.save(item);
    }

    @Override
    public Item update(Long id, Item updated) {
        return itemRepository.findById(id)
                .map(item -> {
                    item.setName(updated.getName());
                    item.setDescription(updated.getDescription());
                    item.setPrice(updated.getPrice());
                    item.setStock(updated.getStock());
                    return itemRepository.save(item);
                })
                .orElseThrow(() -> new RuntimeException("Item not found"));
    }

    @Override
    public void delete(Long id) {
        itemRepository.deleteById(id);
    }
}
