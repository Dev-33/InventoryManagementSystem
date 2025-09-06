package com.example.InventoryManagementSystem.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ManageProduct_List")
public class ProductManageEntity {
    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;


    @Column(name = "Name", nullable = false)
    private String name;
    @Column(name = "Quantity",nullable = false)
    private int quantity;
    @Column(name = "Price",nullable = false)
    private double price;
    @Column(name = "Description",nullable = false)
    private String description;
    @Column(name="Category_id",nullable = false)
    private  UUID category_id;
    @Column(name = "Category_name",nullable = false)
    private String category_name;
    @ManyToOne
    @JoinColumn(name="user_id",nullable = false)
    private User user;

}
