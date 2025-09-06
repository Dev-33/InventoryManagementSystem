package com.example.InventoryManagementSystem.Controller;

import com.example.InventoryManagementSystem.Entity.CustomerEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.Service.ServiceImpl.CustomerServiceImpl;
import com.example.InventoryManagementSystem.Service.UserService;

import com.example.InventoryManagementSystem.dto.Customerdto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/Customer_List")
public class CustomerController {
    @Autowired
    private CustomerServiceImpl customerService;

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<Customerdto> CreateNewCustomer(@RequestBody Customerdto customerdto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.findUserByEmail(email);

        if (user != null) {


            // ✅ Now create the new category
            Customerdto customerU1 = customerService.Create_Customer(customerdto, user);
            if (customerU1 != null) {
                return new ResponseEntity<>(customerU1, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }


    @GetMapping
    public ResponseEntity<List<CustomerEntity>> GetAllCustomers(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if(Checker!=null) {
            List<CustomerEntity> AllCustomers = customerService.GetAllCustomers();
            if (AllCustomers != null) {
                return new ResponseEntity<>(AllCustomers, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/user")
    public ResponseEntity<List<Customerdto>> GetAllCustomersofUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.findUserByEmail(email);

        if (user != null) {
            List<CustomerEntity> userCategories = customerService.GetAllCustomers_of_user_Service(user);
            List<Customerdto> categoryDtos = userCategories.stream()
                    .map(c -> new Customerdto(c.getId(),c.getName(),c.getContact_number(),c.getEmail()))
                    .toList();
            return new ResponseEntity<>(categoryDtos, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }


    @GetMapping("{id}")
    public ResponseEntity<Customerdto> GetCustomerById(@PathVariable("id") UUID id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if(Checker!=null) {
            Customerdto x = customerService.GetCustomerById(id);
            if (x != null)
                return new ResponseEntity<>(x, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("{id}")
    public ResponseEntity<Customerdto> UpdateCustomerById(@RequestBody Customerdto customerdto,@PathVariable UUID id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if(Checker!=null) {
            Customerdto x = customerService.UpdateCustomerById(customerdto, id);
            if (x != null)
                return new ResponseEntity<>(x, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Customerdto> DeleteCustomerById(@PathVariable("id") UUID id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if(Checker!=null) {
            Customerdto x = customerService.DeleteCustomerById(id);
            if (x != null)
                return new ResponseEntity<>(x, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
