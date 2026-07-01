package com.example.inventory.controller;

import com.example.inventory.dto.UpdateQuantityRequest;
import com.example.inventory.entity.InventoryItem;
import com.example.inventory.service.InventoryItemService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class InventoryItemController {

    private final InventoryItemService service;

    public InventoryItemController(InventoryItemService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<InventoryItem> createItem(
            @Valid @RequestBody InventoryItem item) {

        return ResponseEntity.ok(service.createItem(item));
    }

    @GetMapping("/{playerId}")
    public ResponseEntity<List<InventoryItem>> getItemsByPlayerId(
            @PathVariable Long playerId) {

        return ResponseEntity.ok(
                service.getItemsByPlayerId(playerId)
        );
    }

    @GetMapping("/{playerId}/rare")
    public ResponseEntity<List<InventoryItem>> getRareItems(
            @PathVariable Long playerId) {

        return ResponseEntity.ok(
                service.getRareItems(playerId)
        );
    }

    @PutMapping("/{id}/quantity")
    public ResponseEntity<InventoryItem> updateQuantity(
            @PathVariable Long id,
            @Valid @RequestBody UpdateQuantityRequest request) {

        return ResponseEntity.ok(
                service.updateQuantity(id, request.getQuantity())
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteItem(
            @PathVariable Long id) {

        service.deleteItem(id);

        return ResponseEntity.ok("Item deleted successfully");
    }
}