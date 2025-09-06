package com.example.InventoryManagementSystem.Controller;


import com.example.InventoryManagementSystem.Entity.CategoryEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.Service.CategoryService;
import com.example.InventoryManagementSystem.Service.UserService;
import com.example.InventoryManagementSystem.dto.Categorydto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/Category_List")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @Autowired
    private UserService userService;


    @PostMapping
    public ResponseEntity<Categorydto> CreateNewCategory(@RequestBody Categorydto categorydto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.findUserByEmail(email);

        if (user != null) {

            // ✅ Now create the new category
            Categorydto categoryU1 = categoryService.Create_Category(categorydto, user);
            if (categoryU1 != null) {
                return new ResponseEntity<>(categoryU1, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }


    @GetMapping("/user")
    public ResponseEntity<List<Categorydto>> GetAllCategoriesofUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.findUserByEmail(email);

        if (user != null) {
            List<CategoryEntity> userCategories = categoryService.GetAllCategories_of_user_Service(user);
            List<Categorydto> categoryDtos = userCategories.stream()
                    .map(category -> new Categorydto(category.getId(), category.getName()))
                    .toList();
            return new ResponseEntity<>(categoryDtos, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }
@GetMapping
public ResponseEntity<List<Categorydto>> GetAllCategories(){
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    String email = authentication.getName();
    User Checker = userService.findUserByEmail(email);

    if (Checker != null) {
        List<CategoryEntity> allCategories = categoryService.GetAllCategories();

        // Convert List<CategoryEntity> to List<Categorydto>
        List<Categorydto> categoryDtos = allCategories.stream()
                .map(category -> new Categorydto(category.getId(), category.getName()))
                .toList();

        return new ResponseEntity<>(categoryDtos, HttpStatus.OK);
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}


    @GetMapping("{id}")
    public ResponseEntity<Categorydto> GetCategoryById(@PathVariable UUID id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if(Checker!=null) {
            Categorydto x = categoryService.GetCategoryById(id);
            if (x != null)
                return new ResponseEntity<>(x, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("{id}")
    public ResponseEntity<Categorydto> UpdateCategoryById(@RequestBody Categorydto categorydto,@PathVariable UUID id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if(Checker!=null) {
            Categorydto x = categoryService.UpdateCategoryById(categorydto, id);
            if (x != null)
                return new ResponseEntity<>(x, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Categorydto> DeleteCustomerById(@PathVariable("id") UUID id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if(Checker!=null) {
            Categorydto x = categoryService.DeleteCategoryById(id);
            if (x != null)
                return new ResponseEntity<>(x, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
