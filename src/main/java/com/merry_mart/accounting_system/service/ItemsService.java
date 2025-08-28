package com.merry_mart.accounting_system.service;

import com.merry_mart.accounting_system.model.Items;
import com.merry_mart.accounting_system.repository.ItemsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemsService {

    private final ItemsRepository itemRepository;

    public ItemsService(ItemsRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    // ------------------ CREATE ------------------
    /**
     * Save a new item to the database.
     */
    public void createItem(Items item) {
        itemRepository.createItem(item);
    }

    // ------------------ READ ------------------
    /**
     * Get all items from the database.
     */
    public List<Items> getAllItems() {
        return itemRepository.selectAllItems();
    }

    /**
     * Get a single item by ID.
     */
    public Items getItemById(int id) {
        return itemRepository.selectItemById(id);
    }

    // ------------------ UPDATE ------------------
    /**
     * Update an existing item.
     */
    public void updateItem(Items item) {
        itemRepository.updateItem(item);
    }

    // ------------------ DELETE ------------------
    /**
     * Delete an item by ID.
     */
    public void deleteItem(int id) {
        itemRepository.deleteItem(id);
    }
}
