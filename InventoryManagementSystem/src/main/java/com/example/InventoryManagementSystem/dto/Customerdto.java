package com.example.InventoryManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data  // Generates Getters, Setters, equals(), hashCode(), and toString()
@AllArgsConstructor
@NoArgsConstructor
public class Customerdto {
    private UUID id;
    private String name;
    private long contact_number;
    private String email;
}
