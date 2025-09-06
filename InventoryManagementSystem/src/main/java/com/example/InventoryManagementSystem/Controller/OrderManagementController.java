package com.example.InventoryManagementSystem.Controller;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import com.example.InventoryManagementSystem.Convertor.PDFService;
import com.example.InventoryManagementSystem.Entity.OrderManageEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.Repository.OrderManageRepo;
import com.example.InventoryManagementSystem.Service.ServiceImpl.OrderManageServiceImpl;
import com.example.InventoryManagementSystem.Service.UserService;
import com.example.InventoryManagementSystem.dto.OM_Responsedto;
import com.example.InventoryManagementSystem.dto.OMdto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderManagementController {

    @Autowired
    private OrderManageServiceImpl orderService;

    @Autowired
    private UserService userService;

    @Autowired
    private PDFService pdfService;

    @Autowired
    private OrderManageRepo orderRepository;


@PostMapping("/create")
public ResponseEntity<?> createOrder(@RequestBody OMdto order) {
    try {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return new ResponseEntity<>("Unauthorized: User not authenticated", HttpStatus.UNAUTHORIZED);
        }

        String email = authentication.getName();
        User user = userService.findUserByEmail(email);
        if (user == null) {
            return new ResponseEntity<>("Unauthorized: User not found", HttpStatus.UNAUTHORIZED);
        }

        // Check if customerId is null
        if (order.getCustomerId() == null) {
            return new ResponseEntity<>("Customer ID is required.", HttpStatus.BAD_REQUEST);
        }

        // Fetch existing orders for the user
        List<OrderManageEntity> existingOrders = orderRepository.findByUser(user);

        // If there are existing orders, enforce the first order's customer as default
        if (!existingOrders.isEmpty()) {
            UUID firstOrderCustomerId = existingOrders.get(0).getCustomer().getId();
            if (!order.getCustomerId().equals(firstOrderCustomerId)) {
                return new ResponseEntity<>("You cannot switch customers. Please clear existing orders first.", HttpStatus.BAD_REQUEST);
            }
        }

        // Check if the product is already ordered by the user
        boolean isProductAlreadyOrdered = orderRepository.existsByUserAndProduct_Id(user, order.getProductId());
        if (isProductAlreadyOrdered) {
            return new ResponseEntity<>("Order already exists for this product. Please update the quantity instead.", HttpStatus.BAD_REQUEST);
        }

        // Create the order
        OM_Responsedto savedOrder = orderService.Create_OM(order, user);
        return ResponseEntity.ok(savedOrder);
    } catch (RuntimeException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    } catch (Exception e) {
        return new ResponseEntity<>("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}


    // Get All Orders for the authenticated user
    @GetMapping("/user")
    public ResponseEntity<List<OM_Responsedto>> getAllOrdersOfUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.findUserByEmail(email);

        if (user != null) {
            List<OM_Responsedto> userOrders = orderService.GetAllOrders_of_user_Service(user);
            return ResponseEntity.ok(userOrders);
        }

        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    // Update Order by ID
    @PutMapping("/update/{orderId}")
    public ResponseEntity<OM_Responsedto> updateOrder(@PathVariable UUID orderId, @RequestBody OMdto updatedOrder) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.findUserByEmail(email);

        if (user != null) {
            OM_Responsedto updated = orderService.UpdateOMById(updatedOrder, orderId, user);
            return ResponseEntity.ok(updated);
        }

        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    // Delete Order by ID
    @DeleteMapping("/delete/{orderId}")
    public ResponseEntity<String> deleteOrder(@PathVariable UUID orderId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.findUserByEmail(email);

        if (user != null) {
            orderService.DeleteOMById(orderId, user);
            return ResponseEntity.ok("Order deleted successfully.");
        }

        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    @GetMapping("/generate-pdf")
    public ResponseEntity<InputStreamResource> generatePDF() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.findUserByEmail(email);

        if (user == null) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }

        try {
            // Fetch orders for the authenticated user
            List<OM_Responsedto> orders = orderService.GetAllOrders_of_user_Service(user);

            if (orders.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            // Generate the PDF
            InputStreamResource pdfResource = pdfService.generatePDF(orders);

            // Set HTTP headers for PDF file download
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=OrderReport.pdf");

            // Clear all orders after generating the PDF
            orderService.createPDFAndClearOrders(user);

            // Return the PDF as a downloadable file response
            return ResponseEntity.ok()
                    .headers(headers)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfResource);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new InputStreamResource(new ByteArrayInputStream(("Error generating PDF: " + e.getMessage()).getBytes())));
        }
    }
}