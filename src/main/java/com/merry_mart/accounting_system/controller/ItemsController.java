package com.merry_mart.accounting_system.controller;

import com.merry_mart.accounting_system.model.Items;
import com.merry_mart.accounting_system.service.ItemsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items") // Base URL for items
public class ItemsController {

    private final ItemsService itemService;

    public ItemsController(ItemsService itemService) {
        this.itemService = itemService;
    }

    // ------------------ CREATE ------------------
    @PostMapping
    public ResponseEntity<Items> createItem(@RequestBody Items item) {
        itemService.createItem(item);
        return ResponseEntity.ok(item); // return saved item with ID
    }

    // ------------------ READ ------------------
    @GetMapping
    public ResponseEntity<List<Items>> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Items> getItemById(@PathVariable int id) {
        Items item = itemService.getItemById(id);
        if (item != null) {
            return ResponseEntity.ok(item);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    // ------------------ UPDATE ------------------
    @PutMapping("/{id}")
    public ResponseEntity<String> updateItem(@PathVariable int id, @RequestBody Items item) {
        item.setItemId(id);
        itemService.updateItem(item);
        return ResponseEntity.ok("Item with ID " + id + " updated successfully");
    }

    // ------------------ DELETE ------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteItem(@PathVariable int id) {
        itemService.deleteItem(id);
        return ResponseEntity.ok("Item with ID " + id + " deleted successfully");
    }


}
