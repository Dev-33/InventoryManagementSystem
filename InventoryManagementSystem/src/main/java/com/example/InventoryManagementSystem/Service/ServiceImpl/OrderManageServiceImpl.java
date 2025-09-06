package com.example.InventoryManagementSystem.Service.ServiceImpl;

import com.example.InventoryManagementSystem.Convertor.PDFService;
import com.example.InventoryManagementSystem.Entity.CustomerEntity;
import com.example.InventoryManagementSystem.Entity.OrderManageEntity;
import com.example.InventoryManagementSystem.Entity.ProductManageEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.Mapper.OrderManageMapper;
import com.example.InventoryManagementSystem.Repository.CustomerRepo;
import com.example.InventoryManagementSystem.Repository.OrderManageRepo;
import com.example.InventoryManagementSystem.Repository.ProductManageRepo;
import com.example.InventoryManagementSystem.Service.OrderManageService;
import com.example.InventoryManagementSystem.dto.OM_Responsedto;
import com.example.InventoryManagementSystem.dto.OMdto;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.*;
import java.util.stream.Collectors;
//
//@Component
//@Transactional
//public class OrderManageServiceImpl implements OrderManageService {
//    @Autowired
//    private OrderManageMapper orderManageMapper;
//    @Autowired
//    private ProductManageRepo productRepository;
//    @Autowired
//    private OrderManageRepo orderRepository;
//    @Autowired
//    private CustomerRepo customerRepository;
//
//    private Long initialCustomerId = null;
//
//    public OM_Responsedto Create_OM(OMdto orderDto, User checker) {
//        // Ensure only one customer is allowed in the table until cleared
//        if (initialCustomerId == null) {
//            initialCustomerId = orderDto.getCustomerId();
//        }
//
//        // Check if customer is trying to change customer during the ordering process
//        if (!orderDto.getCustomerId().equals(initialCustomerId)) {
//            throw new RuntimeException("You can only order for one customer until the order table is cleared.");
//        }
//
//        // Check if the product is already ordered by the same customer
//        boolean isProductAlreadyOrdered = orderRepository.existsByCustomer_IdAndProduct_Id(orderDto.getCustomerId(), orderDto.getProductId());
//        if (isProductAlreadyOrdered) {
//            throw new RuntimeException("You have already ordered this product. Please delete the previous order first.");
//        }
//
//        // Fetch product and customer entities
//        ProductManageEntity product = productRepository.findById(orderDto.getProductId()).orElseThrow(() -> new RuntimeException("Product not found"));
//        CustomerEntity customer = customerRepository.findById(orderDto.getCustomerId()).orElseThrow(() -> new RuntimeException("Customer not found"));
//
//        // Check stock availability
//        if (orderDto.getQuantity() > product.getQuantity()) {
//            throw new RuntimeException("Insufficient stock available");
//        }
//
//        // Create and save the order
//        OrderManageEntity order = new OrderManageEntity();
//        order.setProduct(product);
//        order.setCustomer(customer);
//        order.setQuantity(orderDto.getQuantity());
//        order.setPname(product.getName());
//        order.setPrice(product.getPrice());
//        order.setDescription(product.getDescription()); // Use product description
//        order.setSubtotal(product.getPrice() * orderDto.getQuantity());
//        order.setUser(checker);
//
//        // Save the order to the repository
//        OrderManageEntity savedOrder = orderRepository.save(order);
//
//        return new OM_Responsedto(
//                savedOrder.getId(),
//                savedOrder.getProduct().getId(),
//                savedOrder.getPname(),
//                savedOrder.getDescription(),
//                savedOrder.getQuantity(),
//                savedOrder.getPrice(),
//                savedOrder.getDescription(),
//                savedOrder.getSubtotal()
//        );
//    }
//
//
//    @Transactional
//    public void deleteAllOrders() {
//        orderRepository.deleteAll(); // Deletes all records from the OrderManageEntity table
//    }
//
//
//    @Override
//    public List<OM_Responsedto> GetAllOM() {
//        // Fetch all orders and convert them to DTOs
//        List<OrderManageEntity> orders = orderRepository.findAll();
//        List<OM_Responsedto> orderResponseDTOs = new ArrayList<>();
//        for (OrderManageEntity order : orders) {
//            OM_Responsedto orderResponseDTO = orderManageMapper.ConvertOMEntity_to_dto(order);
//            orderResponseDTOs.add(orderResponseDTO);
//        }
//        return orderResponseDTOs;
//    }
//
//    @Override
//    public OrderManageEntity GetOMById(Long orderId) {
//        return orderRepository.findById(orderId).orElse(null);
//    }
//
//    @Override
//    public OM_Responsedto UpdateOMById(OMdto orderRequest, Long orderId, User checker) {
//        // Fetch the existing order by ID and ensure it belongs to the user
//        OrderManageEntity existingOrder = orderRepository.findById(orderId)
//                .filter(order -> order.getUser().getId().equals(checker.getId())) // Ensure ownership
//                .orElseThrow(() -> new RuntimeException("Order not found or you don't have permission to update this order"));
//
//        // Fetch the product to validate stock availability
//        ProductManageEntity product = productRepository.findById(orderRequest.getProductId())
//                .orElseThrow(() -> new RuntimeException("Product not found"));
//
//        // Check stock availability for the updated quantity
//        if (orderRequest.getQuantity() > product.getQuantity()) {
//            throw new RuntimeException("Insufficient stock available");
//        }
//
//        // Update the order fields
//        existingOrder.setQuantity(orderRequest.getQuantity());
//        existingOrder.setDescription(product.getDescription());
//        existingOrder.setPrice(product.getPrice());
//        existingOrder.setSubtotal(orderRequest.getQuantity() * product.getPrice());
//        existingOrder.setProduct(product);
//        existingOrder.setPname(product.getName());
//
//        // Save the updated order
//        OrderManageEntity updatedOrder = orderRepository.save(existingOrder);
//
//        // Return the updated order response DTO
//        return orderManageMapper.ConvertOMEntity_to_dto(updatedOrder);
//    }
//
//    @Override
//    public void DeleteOMById(Long orderId, User checker) {
//        // Fetch the order by ID and ensure it belongs to the user
//        OrderManageEntity order = orderRepository.findById(orderId)
//                .filter(ord -> ord.getUser().getId().equals(checker.getId())) // Ensure ownership
//                .orElseThrow(() -> new RuntimeException("Order not found or you don't have permission to delete this order"));
//
//        // Restore the product stock if needed
//        ProductManageEntity product = order.getProduct();
//        product.setQuantity(product.getQuantity() + order.getQuantity());
//        productRepository.save(product);
//
//        // Delete the order
//        orderRepository.deleteById(orderId);
//    }
//
//    @Transactional
//    public void Update_Product_Order_Is_Placed() {
//        // Update product quantities based on orders
//        List<OrderManageEntity> orders = orderRepository.findAll();
//
//        for (OrderManageEntity order : orders) {
//            ProductManageEntity product = order.getProduct();
//            if (product != null) {
//                int orderedQuantity = order.getQuantity();
//
//                // Check if there's enough stock for the order
//                if (product.getQuantity() >= orderedQuantity) {
//                    product.setQuantity(product.getQuantity() - orderedQuantity);
//                    productRepository.save(product);
//                    System.out.println("Updated Product ID: " + product.getId() + ", Remaining Quantity: " + product.getQuantity());
//                } else {
//                    System.out.println("Not enough stock for Product ID: " + product.getId());
//                }
//            }
//        }
//    }
//
//    public void createPDFAndClearOrders() {
//        // Logic to generate PDF goes here...
//
//        // Delete all orders in the table
//        orderRepository.deleteAll();
//    }
//
//    @Transactional
//    public void resetOrderAutoIncrement() {
//        // Reset the auto-increment for the order table after deletion
//        orderRepository.resetAutoIncrement(); // Assuming repository handles this
//    }
//
//    @Transactional
//    public int countOrders() {
//        return (int) orderRepository.count(); // ✅ Count total categories
//    }
//
//    @Override
//    public List<OM_Responsedto> GetAllOrders_of_user_Service(User user) {
//        // Fetch all orders for the user from the repository
//        List<OrderManageEntity> orders = orderRepository.findByUserId(user.getId());
//
//        // Convert the List<OrderManageEntity> to List<OM_Responsedto>
//        List<OM_Responsedto> orderDtos = new ArrayList<>();
//        for (OrderManageEntity order : orders) {
//            // Convert each OrderManageEntity to OM_Responsedto
//            OM_Responsedto orderDto = new OM_Responsedto(
//                    order.getId(),
//                    order.getProduct().getId(),
//                    order.getPname(),
//                    order.getDescription(),
//                    order.getQuantity(),
//                    order.getPrice(),
//                    order.getDescription(),
//                    order.getSubtotal()
//            );
//            orderDtos.add(orderDto); // Add the DTO to the list
//        }
//
//        return orderDtos; // Return the converted list of DTOs
//    }
//
//}



























@Component
@Transactional
public class OrderManageServiceImpl implements OrderManageService {

    @Autowired
    private OrderManageMapper orderManageMapper;

    @Autowired
    private ProductManageRepo productRepository;

    @Autowired
    private OrderManageRepo orderRepository;

    @Autowired
    private CustomerRepo customerRepository;
    @Autowired
    private PDFService pdfService;


    @Override
    public OM_Responsedto Create_OM(OMdto orderDto, User user) {
        if (orderDto.getCustomerId() == null) {
            throw new RuntimeException("Customer ID is required.");
        }

        // Fetch the customer and ensure it belongs to the user
        CustomerEntity customer = customerRepository.findById(orderDto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (!customer.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Customer does not belong to the authenticated user");
        }

        // Fetch existing orders for the user
        List<OrderManageEntity> existingOrders = orderRepository.findByUser(user);

        // If there are existing orders, enforce the first order's customer as default
        if (!existingOrders.isEmpty()) {
            UUID firstOrderCustomerId = existingOrders.get(0).getCustomer().getId();
            if (!orderDto.getCustomerId().equals(firstOrderCustomerId)) {
                throw new RuntimeException("You cannot switch customers. Please clear existing orders first.");
            }
        }

        // Check if the product is already ordered by the user
        boolean isProductAlreadyOrdered = orderRepository.existsByUserAndProduct_Id(user, orderDto.getProductId());
        if (isProductAlreadyOrdered) {
            throw new RuntimeException("Order already exists for this product. Please update the quantity instead.");
        }

        // Fetch the product
        ProductManageEntity product = productRepository.findById(orderDto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Check if the requested quantity exceeds the available stock
        if (orderDto.getQuantity() > product.getQuantity()) {
            throw new RuntimeException("Insufficient stock available. Only " + product.getQuantity() + " items left.");
        }

        // Create and save the order
        OrderManageEntity order = new OrderManageEntity();
        order.setProduct(product);
        order.setCustomer(customer);
        order.setQuantity(orderDto.getQuantity());
        order.setPname(product.getName());
        order.setPrice(product.getPrice());
        order.setDescription(product.getDescription());
        order.setSubtotal(product.getPrice() * orderDto.getQuantity());
        order.setUser(user);
        OrderManageEntity savedOrder = orderRepository.save(order);

        // Update the product quantity
        product.setQuantity(product.getQuantity() - orderDto.getQuantity());
        productRepository.save(product);

        return new OM_Responsedto(
                savedOrder.getId(),
                savedOrder.getProduct().getId(),
                savedOrder.getPname(),
                savedOrder.getDescription(),
                savedOrder.getCustomer().getName(),
                savedOrder.getQuantity(),
                savedOrder.getPrice(),
                savedOrder.getDescription(),
                savedOrder.getSubtotal()
        );
    }

    @Override
    public List<OM_Responsedto> GetAllOM() {
        return List.of();
    }

    @Override
    public OrderManageEntity GetOMById(UUID id) {
        return null;
    }

    public boolean isCustomerAlreadyInUse(User user, UUID customerId) {
        return orderRepository.existsByUserAndProduct_Id(user, customerId);
    }

    @Override
    public boolean isProductAlreadyOrdered(User user, UUID productId) {
        return orderRepository.existsByUserAndProduct_Id(user, productId);
    }


    public List<OM_Responsedto> GetMergedOrdersForUser(User user) {
        // Fetch all orders for the user
        List<OrderManageEntity> userOrders = orderRepository.findByUser(user);

        // Merge orders with the same product
        Map<UUID, OM_Responsedto> mergedOrdersMap = new HashMap<>();

        for (OrderManageEntity order : userOrders) {
            UUID productId = order.getProduct().getId();
            if (mergedOrdersMap.containsKey(productId)) {
                // If the product already exists, update the quantity and subtotal
                OM_Responsedto existingOrder = mergedOrdersMap.get(productId);
                existingOrder.setQuantity(existingOrder.getQuantity() + order.getQuantity());
                existingOrder.setSubtotal(existingOrder.getSubtotal() + order.getSubtotal());
            } else {
                // If the product does not exist, add it to the map
                OM_Responsedto newOrder = new OM_Responsedto(
                        order.getId(),
                        order.getProduct().getId(),
                        order.getPname(),
                        order.getDescription(),
                        order.getCustomer().getName(),
                        order.getQuantity(),
                        order.getPrice(),
                        order.getDescription(),
                        order.getSubtotal()
                );
                mergedOrdersMap.put(productId, newOrder);
            }
        }

        // Convert the map values to a list
        return new ArrayList<>(mergedOrdersMap.values());
    }
    @Override
    public void createPDFAndClearOrders(User user) {
        // Fetch all orders for the user
        List<OrderManageEntity> userOrders = orderRepository.findByUser(user);

        // Convert OrderManageEntity to OM_Responsedto
        List<OM_Responsedto> orderResponses = userOrders.stream()
                .map(order -> new OM_Responsedto(
                        order.getId(),
                        order.getProduct().getId(),
                        order.getPname(),
                        order.getDescription(),
                        order.getCustomer().getName(),
                        order.getQuantity(),
                        order.getPrice(),
                        order.getDescription(),
                        order.getSubtotal()

                ))
                .collect(Collectors.toList());

        try {
            // Generate the PDF
            pdfService.generatePDF(orderResponses);
        } catch (IOException e) {
            System.err.println("Error generating PDF: " + e.getMessage());
            throw new RuntimeException("Failed to generate PDF", e);
        }

        // Decrement product quantities based on the user's orders
        for (OrderManageEntity order : userOrders) {
            ProductManageEntity product = order.getProduct();
            if (product != null) {
                product.setQuantity(product.getQuantity() - order.getQuantity());
                productRepository.save(product);
            }
        }

        // Delete all orders for the user
        orderRepository.deleteByUser(user);
    }



    @Override
    public List<OM_Responsedto> GetAllOrders_of_user_Service(User user) {
        // Fetch all orders for the user
        List<OrderManageEntity> userOrders = orderRepository.findByUser(user);

        // Convert to DTOs
        List<OM_Responsedto> orderDtos = new ArrayList<>();
        for (OrderManageEntity order : userOrders) {
            OM_Responsedto orderDto = new OM_Responsedto(
                    order.getId(),
                    order.getProduct().getId(),
                    order.getPname(),
                    order.getDescription(),
                    order.getCustomer().getName(),
                    order.getQuantity(),
                    order.getPrice(),
                    order.getDescription(),
                    order.getSubtotal()
            );
            orderDtos.add(orderDto);
        }

        return orderDtos;
    }

    @Override
    public void deleteAllOrdersForUser(User user) {
        orderRepository.deleteByUser(user);
    }

    @Override
    public void Update_Product_Order_Is_Placed(User user) {

    }

    @Override
    public OM_Responsedto UpdateOMById(OMdto updatedOrder, UUID orderId, User user) {
        // Fetch the existing order and ensure it belongs to the user
        OrderManageEntity existingOrder = orderRepository.findById(orderId)
                .filter(order -> order.getUser().getId().equals(user.getId()))
                .orElseThrow(() -> new RuntimeException("Order not found or you don't have permission to update this order"));

        // Fetch the customer and ensure it belongs to the user
        CustomerEntity customer = customerRepository.findById(updatedOrder.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (!customer.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Customer does not belong to the authenticated user");
        }

        // Fetch the product
        ProductManageEntity product = productRepository.findById(updatedOrder.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Update the order
        existingOrder.setCustomer(customer);
        existingOrder.setProduct(product);
        existingOrder.setQuantity(updatedOrder.getQuantity());
        existingOrder.setPname(product.getName());
        existingOrder.setPrice(product.getPrice());
        existingOrder.setDescription(product.getDescription());
        existingOrder.setSubtotal(product.getPrice() * updatedOrder.getQuantity());

        OrderManageEntity updatedOrderEntity = orderRepository.save(existingOrder);

        return new OM_Responsedto(
                updatedOrderEntity.getId(),
                updatedOrderEntity.getProduct().getId(),
                updatedOrderEntity.getPname(),
                updatedOrderEntity.getDescription(),
                updatedOrderEntity.getCustomer().getName(),
                updatedOrderEntity.getQuantity(),
                updatedOrderEntity.getPrice(),
                updatedOrderEntity.getDescription(),
                updatedOrderEntity.getSubtotal()
        );
    }

    @Override
    public void DeleteOMById(UUID orderId, User user) {
        // Fetch the order and ensure it beUUIDs to the user
        OrderManageEntity order = orderRepository.findById(orderId)
                .filter(o -> o.getUser().getId().equals(user.getId()))
                .orElseThrow(() -> new RuntimeException("Order not found or you don't have permission to delete this order"));

        // Delete the order
        orderRepository.deleteById(orderId);
    }
}