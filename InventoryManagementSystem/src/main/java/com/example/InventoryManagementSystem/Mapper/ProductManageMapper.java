package com.example.InventoryManagementSystem.Mapper;
import com.example.InventoryManagementSystem.Entity.ProductManageEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.dto.PMdto;
import org.springframework.stereotype.Component;

@Component
public class ProductManageMapper {
        public ProductManageEntity ConvertPMDTO_to_Entity(PMdto pMdto, User user){
            return new ProductManageEntity(pMdto.getId(),pMdto.getName(),pMdto.getQuantity(),pMdto.getPrice(),pMdto.getDescription(),pMdto.getCategory_id(), pMdto.getCategory_name(),user);
        }


        public PMdto ConvertPMEntity_to_dto(ProductManageEntity productManageEntity){
            return new PMdto(productManageEntity.getId(),productManageEntity.getName(),productManageEntity.getQuantity(),productManageEntity.getPrice(),productManageEntity.getDescription(),productManageEntity.getCategory_id(), productManageEntity.getCategory_name());
        }

}
