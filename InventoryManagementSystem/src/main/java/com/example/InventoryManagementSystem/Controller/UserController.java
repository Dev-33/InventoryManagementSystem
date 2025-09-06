package com.example.InventoryManagementSystem.Controller;


import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.Service.UserService;
import com.example.InventoryManagementSystem.dto.Userdto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/User")
public class UserController {
    @Autowired
    private UserService userService;



    @GetMapping
    public ResponseEntity<List<User>> GetAllUser(){
        List<User> AllUser = userService.GetAllUser();
        if(AllUser!=null){
            return new ResponseEntity<>(AllUser,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("{id}")
    public ResponseEntity<Userdto> GetUserById(@PathVariable("id") UUID id){
        Userdto x = userService.GetUserById(id);
        if(x!=null)
            return new ResponseEntity<>(x,HttpStatus.FOUND);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("{id}")
    public ResponseEntity<Userdto> UpdateUserById(@RequestBody Userdto userdto,@PathVariable UUID id){

        Userdto x = userService.UpdateUserById(userdto,id);
        if(x!=null)
            return new ResponseEntity<>(x,HttpStatus.FOUND);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Userdto> DeleteUserById(@PathVariable("id") UUID id){
        Userdto x = userService.DeleteUserById(id);
        if(x!=null)
            return new ResponseEntity<>(x,HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
