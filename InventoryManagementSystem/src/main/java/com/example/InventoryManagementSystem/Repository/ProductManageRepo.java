package com.example.InventoryManagementSystem.Repository;

import com.example.InventoryManagementSystem.Entity.ProductManageEntity;
import com.example.InventoryManagementSystem.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProductManageRepo extends JpaRepository<ProductManageEntity, UUID> {
    List<ProductManageEntity> findByUser(User user);
    List<ProductManageEntity> findByUserId(UUID userId);
}
