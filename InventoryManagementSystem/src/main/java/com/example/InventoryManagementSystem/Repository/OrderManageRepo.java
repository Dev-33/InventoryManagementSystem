package com.example.InventoryManagementSystem.Repository;

import com.example.InventoryManagementSystem.Entity.OrderManageEntity;
import com.example.InventoryManagementSystem.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;



public interface OrderManageRepo extends JpaRepository<OrderManageEntity, UUID> {
    boolean existsByUserAndProduct_Id(User user, UUID productId);
    List<OrderManageEntity> findByUser(User user);
    void deleteByUser(User user);
}