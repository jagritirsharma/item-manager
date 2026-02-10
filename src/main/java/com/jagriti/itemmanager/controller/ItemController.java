package com.jagriti.itemmanager.controller;

import com.jagriti.itemmanager.model.Item;
import com.jagriti.itemmanager.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private ItemService itemService;
    /**
     * Adds a new item to the collection.
     * Validates that name and description are not null/empty.
     *
     * @param item the item to add (JSON body)
     * @return the saved item with generated ID (201 Created), or 400 Bad Request if invalid
     */
    // POST - Add new item
    @PostMapping
    public ResponseEntity<Item> addItem(@RequestBody Item item) {
        // Basic validation
        if (item.getName() == null || item.getName().trim().isEmpty() ||
                item.getDescription() == null || item.getDescription().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }

        Item savedItem = itemService.addItem(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }
    /**
     * Retrieves an item by its ID.
     *
     * @param id the ID of the item
     * @return the item if found (200 OK), or 404 Not Found if not exists
     */
    // GET - Get item by ID
    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {
        Optional<Item> item = itemService.getItemById(id);
        return item.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}