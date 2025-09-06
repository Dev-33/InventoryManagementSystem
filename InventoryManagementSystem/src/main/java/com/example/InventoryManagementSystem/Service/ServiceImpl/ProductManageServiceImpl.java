package com.example.InventoryManagementSystem.Service.ServiceImpl;

import com.example.InventoryManagementSystem.Entity.CategoryEntity;
import com.example.InventoryManagementSystem.Entity.CustomerEntity;
import com.example.InventoryManagementSystem.Entity.ProductManageEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.Mapper.CategoryMapper;
import com.example.InventoryManagementSystem.Mapper.ProductManageMapper;
import com.example.InventoryManagementSystem.Repository.CategoryRepo;
import com.example.InventoryManagementSystem.Repository.ProductManageRepo;
import com.example.InventoryManagementSystem.Service.ProductManageService;
import com.example.InventoryManagementSystem.dto.PMdto;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@Transactional
public class ProductManageServiceImpl implements ProductManageService {
    @Autowired
    private CategoryMapper categoryMapper;

    @Autowired
    private ProductManageRepo productManageRepo;

    @Autowired
    private ProductManageMapper productManageMapper;

    @Autowired
    private CategoryRepo categoryRepo;


    @Override
    public List<ProductManageEntity> GetAllProducts_of_user_Service(User user) {
        return (productManageRepo.findByUserId(user.getId()));
    }




//    }
@Override
public PMdto Create_PM(PMdto new_entry, User user) {


    // ✅ Ensure the category belongs to the authenticated user
    CategoryEntity category = categoryRepo.findById(new_entry.getCategory_id())
            .filter(c -> c.getUser().getId().equals(user.getId())) // ✅ Check user ownership
            .orElse(null);

    if (category != null) {
        ProductManageEntity product = productManageMapper.ConvertPMDTO_to_Entity(new_entry, user);
        product.setCategory_id(category.getId());
        product.setCategory_name(category.getName());

        return productManageMapper.ConvertPMEntity_to_dto(productManageRepo.save(product));
    }

    return null; // ✅ Return null if category doesn't belong to the user
}

    @Override
    public List<ProductManageEntity> GetAllPM() {
        return productManageRepo.findAll();
    }

    @Override
    public PMdto GetPMById(UUID id) {
        ProductManageEntity reqProduct = productManageRepo.findById(id).orElse(null);
        return productManageMapper.ConvertPMEntity_to_dto(reqProduct);
    }




    @Override
    public PMdto UpdatePMById(PMdto newValue, UUID id) {
        ProductManageEntity reqProduct = productManageRepo.findById(id).orElse(null);

        if (reqProduct == null) {
            return null; // ✅ Product not found
        }

        // ✅ Ensure the category belongs to the authenticated user
        CategoryEntity category = categoryRepo.findById(newValue.getCategory_id())
                .filter(c -> c.getUser().getId().equals(reqProduct.getUser().getId())) // ✅ Ownership check
                .orElse(null);

        if (category != null) {
            reqProduct.setName(!newValue.getName().isEmpty() ? newValue.getName() : reqProduct.getName());
            reqProduct.setPrice(newValue.getPrice() != 0 ? newValue.getPrice() : reqProduct.getPrice());
            reqProduct.setDescription(!newValue.getDescription().isEmpty() ? newValue.getDescription() : reqProduct.getDescription());
            reqProduct.setQuantity(newValue.getQuantity() != 0 ? newValue.getQuantity() : reqProduct.getQuantity());
            reqProduct.setCategory_id(newValue.getCategory_id());
            reqProduct.setCategory_name(category.getName());

            ProductManageEntity saved = productManageRepo.save(reqProduct);
            return productManageMapper.ConvertPMEntity_to_dto(saved);
        }

        return null; // ✅ Return null if the category doesn't belong to the user
    }

    @Override
    public PMdto DeletePMById(UUID id) {
        ProductManageEntity product = productManageRepo.findById(id).orElse(null);

        if (product == null) {
            return null; // ✅ Product not found
        }

        // ✅ Ensure user is deleting only their own products
        CategoryEntity category = categoryRepo.findById(product.getCategory_id())
                .filter(c -> c.getUser().getId().equals(product.getUser().getId())) // ✅ Ownership check
                .orElse(null);

        if (category != null) {
            productManageRepo.deleteById(id);
            return productManageMapper.ConvertPMEntity_to_dto(product);
        }

        return null; // ✅ Return null if the category doesn't beUUID to the user
    }
}
