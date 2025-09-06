package com.example.InventoryManagementSystem.Service;

import com.example.InventoryManagementSystem.Entity.CategoryEntity;
import com.example.InventoryManagementSystem.Entity.ProductManageEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.dto.Categorydto;
import com.example.InventoryManagementSystem.dto.PMdto;

import java.util.List;
import java.util.UUID;

public interface ProductManageService {
    PMdto Create_PM(PMdto new_entry, User user);
    List<ProductManageEntity> GetAllPM();
    PMdto GetPMById(UUID id);
     PMdto UpdatePMById(PMdto newValue, UUID id);
     PMdto DeletePMById(UUID id);
    List<ProductManageEntity> GetAllProducts_of_user_Service(User req);

}
