package com.example.InventoryManagementSystem.Mapper;

import com.example.InventoryManagementSystem.Entity.CustomerEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.dto.Customerdto;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CustomerMapper {
    public CustomerEntity ConvertCustomerDTO_to_Entity(Customerdto customerDto, User user) {
        return new CustomerEntity(
                customerDto.getId(),
                customerDto.getName(),
                customerDto.getContact_number(),
                customerDto.getEmail(),
                user
        );
    }

    public Customerdto ConvertCustomerEntity_to_dto(CustomerEntity customerEntity) {
        return new Customerdto(
                customerEntity.getId(),
                customerEntity.getName(),
                customerEntity.getContact_number(),
                customerEntity.getEmail()
        );
    }
}
