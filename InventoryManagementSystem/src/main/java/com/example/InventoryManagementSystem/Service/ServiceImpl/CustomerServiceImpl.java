package com.example.InventoryManagementSystem.Service.ServiceImpl;

import com.example.InventoryManagementSystem.Entity.CategoryEntity;
import com.example.InventoryManagementSystem.Entity.CustomerEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.Mapper.CustomerMapper;
import com.example.InventoryManagementSystem.Repository.CustomerRepo;
import com.example.InventoryManagementSystem.Service.CustomerService;
import com.example.InventoryManagementSystem.dto.Customerdto;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@Transactional
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerMapper customerMapper;
    @Autowired
    private CustomerRepo customerRepo;




    @Override
    public Customerdto Create_Customer(Customerdto new_entry, User user) {

        CustomerEntity NewUser = customerMapper.ConvertCustomerDTO_to_Entity(new_entry, user);
        return customerMapper.ConvertCustomerEntity_to_dto(customerRepo.save(NewUser));
    }


    @Override
    public List<CustomerEntity> GetAllCustomers_of_user_Service(User user) {
        return customerRepo.findByUserId(user.getId());
    }


    @Override
    public List<CustomerEntity> GetAllCustomers() {
        return customerRepo.findAll();
    }

    @Override
    public Customerdto GetCustomerById(UUID id) {
        CustomerEntity request_Customer = customerRepo.findById(id).orElse(null);
        return customerMapper.ConvertCustomerEntity_to_dto(request_Customer);
    }

    @Override
    public Customerdto UpdateCustomerById(Customerdto newValues,UUID id) {
        CustomerEntity request_Customer = customerRepo.findById(id).orElse(null);
        if(request_Customer!=null){
            request_Customer.setName(!newValues.getName().isEmpty()?newValues.getName():request_Customer.getName());
            request_Customer.setEmail(!newValues.getEmail().isEmpty()?newValues.getEmail():request_Customer.getEmail());
            request_Customer.setContact_number(newValues.getContact_number()!=0?newValues.getContact_number():request_Customer.getContact_number());
            return customerMapper.ConvertCustomerEntity_to_dto(customerRepo.save(request_Customer));
        }
        return null;
    }

    @Override
    public Customerdto DeleteCustomerById(UUID id) {
        CustomerEntity request_Customer = customerRepo.findById(id).orElse(null);
        if(request_Customer!=null){
            customerRepo.deleteById(id);
            return  customerMapper.ConvertCustomerEntity_to_dto(request_Customer);
        }
        return null;
    }
}
