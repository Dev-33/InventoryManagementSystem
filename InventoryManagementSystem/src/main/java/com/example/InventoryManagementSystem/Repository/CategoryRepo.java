package com.example.InventoryManagementSystem.Repository;

import com.example.InventoryManagementSystem.Entity.CategoryEntity;
import com.example.InventoryManagementSystem.Entity.CustomerEntity;
import com.example.InventoryManagementSystem.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface CategoryRepo extends JpaRepository<CategoryEntity, UUID> {
    List<CategoryEntity> findByUser(User user);
    List<CategoryEntity> findByUserId(UUID userId);



}
