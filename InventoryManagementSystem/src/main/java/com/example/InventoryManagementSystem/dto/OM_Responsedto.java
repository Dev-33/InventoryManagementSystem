package com.example.InventoryManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OM_Responsedto {
    private UUID id;
    private UUID productId;
    private String productName;
    private String productDescription;
    private String customerName;
    private int quantity;
    private double price;
    private String description;
    private double subtotal;
}
