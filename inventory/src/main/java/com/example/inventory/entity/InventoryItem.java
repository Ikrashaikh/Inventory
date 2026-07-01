package com.example.inventory.entity;

import com.example.inventory.enums.Rarity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "inventory_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryItem implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long playerId;

    @NotBlank(message = "Item name cannot be empty")
    private String itemName;

    @Min(value = 1, message = "Quantity must be greater than 0")
    private Integer quantity;

    @Enumerated(EnumType.STRING)
    private Rarity rarity;
}