package com.example.inventory.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateQuantityRequest {

    @Min(value = 1, message = "Quantity must be greater than 0")
    private int quantity;
}