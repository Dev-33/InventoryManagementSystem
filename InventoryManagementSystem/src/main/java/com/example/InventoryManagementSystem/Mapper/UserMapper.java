package com.example.InventoryManagementSystem.Mapper;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.dto.Userdto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;

@Component
public class UserMapper {
        public User ConvertUserDTO_to_Entity(Userdto userdto){
            return new User(userdto.getId(),userdto.getUsername(),userdto.getEmail(),userdto.getPassword()
            ,new ArrayList<>(), new ArrayList<>(),new ArrayList<>(), new ArrayList<>(),new HashSet<>());
        }

        public Userdto ConvertUserEntity_to_dto(User user){
            return new Userdto(user.getId(),user.getUsername(),user.getEmail(),user.getPassword());

        }

}
