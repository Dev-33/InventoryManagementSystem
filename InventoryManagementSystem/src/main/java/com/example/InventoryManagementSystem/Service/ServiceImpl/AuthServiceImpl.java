package com.example.InventoryManagementSystem.Service.ServiceImpl;

import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.Repository.UserRepo;
import com.example.InventoryManagementSystem.Service.AuthService;
import com.example.InventoryManagementSystem.config.JwtTokenProvider;
import com.example.InventoryManagementSystem.dto.LoginDto;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private  JwtTokenProvider jwtTokenProvider;
//
    @Override
    public String login(LoginDto loginDto) {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    loginDto.getEmail(),
                    loginDto.getPassword()
            ));

            SecurityContextHolder.getContext().setAuthentication(authentication);

            String token = jwtTokenProvider.generateToken(authentication);

            return token;
        }
}

//🔁 What Happens Behind the Scenes:
//You call:

//java
//Copy code
//authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
//Spring Security uses a built-in component called DaoAuthenticationProvider to handle this.
//
//DaoAuthenticationProvider calls your:
//
//java
//Copy code
//CustomUserDetailsService.loadUserByUsername(email)
//— to fetch user data (email, password, roles) from the database.
//
//It then compares the raw password you gave with the hashed password from DB using the PasswordEncoder.
//
//✅ If matched → returns an Authentication object (meaning user is authenticated).
//❌ If not → throws an exception.
//
//🧠 Why You Don't See the Call:
//You don’t see the call to CustomUserDetailsService directly, because Spring wires it internally into DaoAuthenticationProvider. But it does get called automatically.