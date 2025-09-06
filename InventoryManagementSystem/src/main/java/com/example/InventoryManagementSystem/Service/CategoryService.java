package com.example.InventoryManagementSystem.Service;

import com.example.InventoryManagementSystem.Entity.CategoryEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.dto.Categorydto;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    Categorydto Create_Category(Categorydto new_entry, User user);
    List<CategoryEntity> GetAllCategories();
    List<CategoryEntity> GetAllCategories_of_user_Service(User req);
    Categorydto GetCategoryById(UUID id);
     Categorydto UpdateCategoryById(Categorydto newValue,UUID id);
     Categorydto DeleteCategoryById(UUID id);

}
