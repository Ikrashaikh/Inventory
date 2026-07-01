package com.example.inventory.service;



import com.example.inventory.entity.InventoryItem;

import java.util.List;

public interface InventoryItemService {

    InventoryItem createItem(InventoryItem item);

    List<InventoryItem> getItemsByPlayerId(Long playerId);

    List<InventoryItem> getRareItems(Long playerId);

    InventoryItem updateQuantity(Long id, int quantity);

    void deleteItem(Long id);
}