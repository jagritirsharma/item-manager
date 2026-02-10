package com.jagriti.itemmanager.service;

import com.jagriti.itemmanager.model.Item;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
/**
 * Service layer for managing items in memory.
 * Uses an ArrayList as the data store (non-persistent, data lost on restart).
 */
@Service
public class ItemService {
    private final List<Item> items = new ArrayList<>();
    private Long nextId = 1L;

    public Item addItem(Item item) {
        item.setId(nextId++);
        items.add(item);
        return item;
    }

    public Optional<Item> getItemById(Long id) {
        return items.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }
}