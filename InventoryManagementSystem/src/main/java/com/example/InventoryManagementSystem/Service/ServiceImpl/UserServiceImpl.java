package com.example.InventoryManagementSystem.Service.ServiceImpl;

import com.example.InventoryManagementSystem.Entity.CustomerEntity;
import com.example.InventoryManagementSystem.Entity.Role;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.Mapper.CustomerMapper;
import com.example.InventoryManagementSystem.Mapper.UserMapper;
import com.example.InventoryManagementSystem.Repository.CustomerRepo;
import com.example.InventoryManagementSystem.Repository.RoleRepo;
import com.example.InventoryManagementSystem.Repository.UserRepo;
import com.example.InventoryManagementSystem.Service.CustomerService;
import com.example.InventoryManagementSystem.Service.UserService;
import com.example.InventoryManagementSystem.dto.Customerdto;
import com.example.InventoryManagementSystem.dto.Userdto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserRepo userRepo;


@Autowired
private RoleRepo r;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Userdto Create_User(Userdto new_entry) {

        if (new_entry.getPassword() == null || new_entry.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        // Encode password before saving
        new_entry.setPassword(passwordEncoder.encode(new_entry.getPassword()));

            User NewUser = userMapper.ConvertUserDTO_to_Entity(new_entry);
            Role userRole = r.findByName("USER").orElseThrow(()->new RuntimeException("Role Not Found"));
            NewUser.setRoles(Collections.singleton(userRole));
            return userMapper.ConvertUserEntity_to_dto(userRepo.save(NewUser));
    }

    @Override
    public List<User> GetAllUser() {
            return userRepo.findAll();
    }

    @Override
    public Userdto GetUserById(UUID id) {
            User request_user = userRepo.findById(id).orElse(null);
            return userMapper.ConvertUserEntity_to_dto(request_user);
    }

    @Override
    public Userdto UpdateUserById(Userdto newValue, UUID id) {
            User requested_user = userRepo.findById(id).orElse(null);
            if(requested_user!=null){
                requested_user.setUsername(!newValue.getUsername().isEmpty()?newValue.getUsername():requested_user.getUsername());
                requested_user.setPassword(!newValue.getPassword().isEmpty()?newValue.getPassword():requested_user.getPassword());
                requested_user.setEmail(!newValue.getEmail().isEmpty()?newValue.getEmail():requested_user.getEmail());
                return userMapper.ConvertUserEntity_to_dto(userRepo.save(requested_user));
            }
            return null;
        }

        @Override
        public User findUserByEmail(String Email){
            return userRepo.findByEmail(Email).orElse(null);
        }
    @Override
    public Userdto DeleteUserById(UUID id) {
            User requested_user = userRepo.findById(id).orElse(null);
            if(requested_user!=null){
                userRepo.deleteById(id);
                return  userMapper.ConvertUserEntity_to_dto(requested_user);
            }
            return null;
    }
}
