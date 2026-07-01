package com.example.inventory.service;

import com.example.inventory.entity.InventoryItem;
import com.example.inventory.enums.Rarity;
import com.example.inventory.exception.ItemNotFoundException;
import com.example.inventory.repository.InventoryItemRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryItemServiceImpl implements InventoryItemService {

    private final InventoryItemRepository repository;

    public InventoryItemServiceImpl(InventoryItemRepository repository) {
        this.repository = repository;
    }

    @Override
    @CacheEvict(value = "playerItems", allEntries = true)
    public InventoryItem createItem(InventoryItem item) {
        return repository.save(item);
    }

    @Override
    @Cacheable(value = "playerItems", key = "#playerId")
    public List<InventoryItem> getItemsByPlayerId(Long playerId) {
        return repository.findByPlayerId(playerId);
    }

    @Override
    public List<InventoryItem> getRareItems(Long playerId) {
        return repository.findByPlayerIdAndRarityIn(
                playerId,
                List.of(Rarity.RARE, Rarity.EPIC)
        );
    }

    @Override
    @CacheEvict(value = "playerItems", allEntries = true)
    public InventoryItem updateQuantity(Long id, int quantity) {

        InventoryItem item = repository.findById(id)
                .orElseThrow(() ->
                        new ItemNotFoundException(
                                "Item not found with id: " + id));

        item.setQuantity(quantity);

        return repository.save(item);
    }

    @Override
    @CacheEvict(value = "playerItems", allEntries = true)
    public void deleteItem(Long id) {

        InventoryItem item = repository.findById(id)
                .orElseThrow(() ->
                        new ItemNotFoundException(
                                "Item not found with id: " + id));

        repository.delete(item);
    }
}