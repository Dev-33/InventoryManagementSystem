package com.example.InventoryManagementSystem.dto;

import com.example.InventoryManagementSystem.Entity.CategoryEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PMdto {
    private UUID id;
    private String name;
    private int quantity;
    private double price;
    private String description;
    private UUID category_id;
    private String category_name;

}
