package com.example.InventoryManagementSystem.Service;

import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.dto.Userdto;

import java.util.List;
import java.util.UUID;

public interface UserService {
    Userdto Create_User(Userdto new_entry);
    List<User> GetAllUser();
    Userdto GetUserById(UUID id);
    Userdto UpdateUserById(Userdto newValue,UUID id);
    Userdto DeleteUserById(UUID id);
    public User findUserByEmail(String Email);
}
