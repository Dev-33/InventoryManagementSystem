package com.example.InventoryManagementSystem.Controller;


import com.example.InventoryManagementSystem.Entity.ProductManageEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.Service.CategoryService;
import com.example.InventoryManagementSystem.Service.ServiceImpl.ProductManageServiceImpl;
import com.example.InventoryManagementSystem.Service.UserService;
import com.example.InventoryManagementSystem.dto.PMdto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/PM_List")
public class ProductMangementController {
    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductManageServiceImpl productManageService;

    @Autowired
    private UserService userService;



    @PostMapping
    public ResponseEntity<PMdto> CreateNewPM(@RequestBody PMdto pMdto ){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if (Checker != null) {

            PMdto x = productManageService.Create_PM(pMdto, Checker);
            if (x != null) {
                return new ResponseEntity<>(x, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }


    @GetMapping
    public ResponseEntity<List<ProductManageEntity>> GetAllProducts(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if(Checker!=null) {
            List<ProductManageEntity> AllProducts = productManageService.GetAllPM();
            if (AllProducts != null) {
                return new ResponseEntity<>(AllProducts, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/user")
    public ResponseEntity<List<PMdto>> GetAllProductsofUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.findUserByEmail(email);

        if (user != null) {
            List<ProductManageEntity> userP = productManageService.GetAllProducts_of_user_Service(user);
            List<PMdto> categoryDtos = userP.stream()
                    .map(c -> new PMdto(c.getId(),c.getName(),c.getQuantity(),c.getPrice(),c.getDescription(),c.getCategory_id(),c.getCategory_name()))
                    .toList();
            return new ResponseEntity<>(categoryDtos, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    @GetMapping("{id}")
    public ResponseEntity<PMdto> GetProductById(@PathVariable("id") UUID id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if(Checker!=null) {
            PMdto x = productManageService.GetPMById(id);
            if (x != null)
                return new ResponseEntity<>(x, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("{id}")
    public ResponseEntity<PMdto> UpdatePMById(@RequestBody PMdto pMdto,@PathVariable UUID id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if(Checker!=null) {
            PMdto x = productManageService.UpdatePMById(pMdto, id);
            if (x != null)
                return new ResponseEntity<>(x, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<PMdto> DeleteProductById(@PathVariable("id") UUID id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User Checker = userService.findUserByEmail(email);
        if(Checker!=null) {
            PMdto x = productManageService.DeletePMById(id);
            if (x != null)
                return new ResponseEntity<>(x, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
