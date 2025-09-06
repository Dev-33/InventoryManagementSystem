package com.example.InventoryManagementSystem.Mapper;
import com.example.InventoryManagementSystem.Entity.OrderManageEntity;
import com.example.InventoryManagementSystem.Entity.ProductManageEntity;
import com.example.InventoryManagementSystem.Repository.ProductManageRepo;
import com.example.InventoryManagementSystem.dto.OM_Responsedto;
import com.example.InventoryManagementSystem.dto.OMdto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderManageMapper {
    @Autowired
    private ProductManageRepo productManageRepo;
        public OrderManageEntity ConvertOMDTO_to_Entity(OMdto oMdto){
            OrderManageEntity order = new OrderManageEntity();
            ProductManageEntity product = productManageRepo.findById(oMdto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            // Set product and other fields
            order.setProduct(product);
            order.setQuantity(oMdto.getQuantity());
            order.setPrice(product.getPrice());
            order.setDescription(product.getDescription());

            // Calculate subtotal
            double subtotal = oMdto.getQuantity() * product.getPrice();
            order.setSubtotal(subtotal);

            return order;
        }

        public OM_Responsedto ConvertOMEntity_to_dto(OrderManageEntity order){
            OM_Responsedto orderResponseDTO = new OM_Responsedto();

            orderResponseDTO.setId(order.getId());
            orderResponseDTO.setProductId(order.getProduct().getId());
            orderResponseDTO.setProductName(order.getProduct().getName());
            orderResponseDTO.setProductDescription(order.getProduct().getDescription());
            orderResponseDTO.setQuantity(order.getQuantity());
            orderResponseDTO.setPrice(order.getPrice());
            orderResponseDTO.setDescription(order.getDescription());
            orderResponseDTO.setSubtotal(order.getSubtotal());

            return orderResponseDTO;

        }

}
