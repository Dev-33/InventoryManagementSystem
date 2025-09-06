package com.example.InventoryManagementSystem.Service;

import com.example.InventoryManagementSystem.Entity.CategoryEntity;
import com.example.InventoryManagementSystem.Entity.CustomerEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.dto.Customerdto;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    Customerdto Create_Customer(Customerdto new_entry, User user);
    List<CustomerEntity> GetAllCustomers_of_user_Service(User req);
    List<CustomerEntity> GetAllCustomers();
    Customerdto GetCustomerById(UUID id);
     Customerdto UpdateCustomerById(Customerdto newValue,UUID id);
     Customerdto DeleteCustomerById(UUID id);

}
