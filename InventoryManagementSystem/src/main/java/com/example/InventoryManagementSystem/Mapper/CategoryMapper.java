package com.example.InventoryManagementSystem.Mapper;
import com.example.InventoryManagementSystem.Entity.CategoryEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.dto.Categorydto;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {
        public CategoryEntity ConvertCategoryDTO_to_Entity(Categorydto categorydto, User user){
            return new CategoryEntity(categorydto.getId(),categorydto.getName(),user);
        }

        public Categorydto ConvertCategoryEntity_to_dto(CategoryEntity categoryEntity){
            return new Categorydto(categoryEntity.getId(),categoryEntity.getName());
        }
}
