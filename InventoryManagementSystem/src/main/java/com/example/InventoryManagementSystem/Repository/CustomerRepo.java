package com.example.InventoryManagementSystem.Repository;

import com.example.InventoryManagementSystem.Entity.CategoryEntity;
import com.example.InventoryManagementSystem.Entity.CustomerEntity;
import com.example.InventoryManagementSystem.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface CustomerRepo extends JpaRepository<CustomerEntity, UUID> {
    List<CustomerEntity> findByUser(User user);
    List<CustomerEntity> findByUserId(UUID userId);



}
