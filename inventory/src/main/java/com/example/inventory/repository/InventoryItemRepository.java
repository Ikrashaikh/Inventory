package com.example.inventory.repository;



import com.example.inventory.entity.InventoryItem;
import com.example.inventory.enums.Rarity;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {

    List<InventoryItem> findByPlayerId(Long playerId);

    List<InventoryItem> findByPlayerIdAndRarityIn(
            Long playerId,
            List<Rarity> rarities
    );
}
