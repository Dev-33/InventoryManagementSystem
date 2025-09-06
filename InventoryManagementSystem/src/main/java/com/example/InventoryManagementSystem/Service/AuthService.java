package com.example.InventoryManagementSystem.Service;

import com.example.InventoryManagementSystem.dto.LoginDto;

public interface AuthService {
    String login(LoginDto loginDto);
}
