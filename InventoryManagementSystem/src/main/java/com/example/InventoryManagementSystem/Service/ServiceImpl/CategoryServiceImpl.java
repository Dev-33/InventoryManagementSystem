package com.example.InventoryManagementSystem.Service.ServiceImpl;

import com.example.InventoryManagementSystem.Entity.CategoryEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.Mapper.CategoryMapper;
import com.example.InventoryManagementSystem.Repository.CategoryRepo;
import com.example.InventoryManagementSystem.Service.CategoryService;
import com.example.InventoryManagementSystem.dto.Categorydto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
@Transactional
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;

    @Autowired
    private CategoryRepo categoryRepo;



    @Override
    public Categorydto Create_Category(Categorydto new_entry, User user) {

        // ✅ Convert DTO to Entity and set user
        CategoryEntity NewUser = categoryMapper.ConvertCategoryDTO_to_Entity(new_entry, user);

        // ✅ Save the category in the database
        CategoryEntity savedCategory = categoryRepo.save(NewUser);

        // ✅ Convert back to DTO and return
        return categoryMapper.ConvertCategoryEntity_to_dto(savedCategory);
    }


    @Override
    public List<CategoryEntity> GetAllCategories() {
        return categoryRepo.findAll();
    }

    @Override
    public List<CategoryEntity> GetAllCategories_of_user_Service(User user) {
        return categoryRepo.findByUserId(user.getId());
    }


    @Override
    public Categorydto GetCategoryById(UUID id) {
        CategoryEntity request_Customer = categoryRepo.findById(id).orElse(null);
        return categoryMapper.ConvertCategoryEntity_to_dto(request_Customer);
    }

    @Override
    public Categorydto UpdateCategoryById(Categorydto newValues,UUID id) {
        CategoryEntity request_Category = categoryRepo.findById(id).orElse(null);
        if(request_Category !=null){
            request_Category.setName(!newValues.getName().isEmpty()?newValues.getName(): request_Category.getName());
            return categoryMapper.ConvertCategoryEntity_to_dto(categoryRepo.save(request_Category));
        }
        return null;
    }

    @Override
    public Categorydto DeleteCategoryById(UUID id) {
        CategoryEntity request_Customer = categoryRepo.findById(id).orElse(null);
        if(request_Customer!=null){
            categoryRepo.deleteById(id);
            return  categoryMapper.ConvertCategoryEntity_to_dto(request_Customer);
        }
        return null;
    }
}
