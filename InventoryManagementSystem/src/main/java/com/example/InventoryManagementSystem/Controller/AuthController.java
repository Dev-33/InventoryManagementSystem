package com.example.InventoryManagementSystem.Controller;

import com.example.InventoryManagementSystem.Service.AuthService;
import com.example.InventoryManagementSystem.Service.ServiceImpl.CustomUserDetailsService;
import com.example.InventoryManagementSystem.Service.UserService;
import com.example.InventoryManagementSystem.config.JwtTokenProvider;
import com.example.InventoryManagementSystem.dto.JwtAuthResponse;
import com.example.InventoryManagementSystem.dto.LoginDto;
import com.example.InventoryManagementSystem.dto.Userdto;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private AuthService authService;
    private UserService userService;

    // Build Login REST API
    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponse> login(@RequestBody LoginDto loginDto) {
        String token = authService.login(loginDto);

        JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
        jwtAuthResponse.setAccessToken(token);

        return new ResponseEntity<>(jwtAuthResponse, HttpStatus.OK);
    }
    @PostMapping("/signup")
    public ResponseEntity<Userdto> CreateNewUser(@RequestBody Userdto userdto){
        Userdto Udto = userService.Create_User(userdto);
        if (Udto!=null){
            return new ResponseEntity<>(Udto, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }


}