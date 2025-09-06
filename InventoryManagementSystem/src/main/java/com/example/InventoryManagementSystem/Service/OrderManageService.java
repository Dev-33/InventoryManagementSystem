//package com.example.InventoryManagementSystem.Service;
//
//import com.example.InventoryManagementSystem.Entity.OrderManageEntity;
//import com.example.InventoryManagementSystem.Entity.ProductManageEntity;
//import com.example.InventoryManagementSystem.Entity.User;
//import com.example.InventoryManagementSystem.dto.OM_Responsedto;
//import com.example.InventoryManagementSystem.dto.OMdto;
//import java.util.List;
//
//
//public interface OrderManageService {
//    OM_Responsedto Create_OM(OMdto new_entry,User checker);
//    List<OM_Responsedto> GetAllOM();
//    OrderManageEntity GetOMById(Long id);
//     OM_Responsedto UpdateOMById(OMdto newValue,Long id,User checker);
//     void DeleteOMById(Long id,User checker);
//    List<OM_Responsedto> GetAllOrders_of_user_Service(User req);
//}


package com.example.InventoryManagementSystem.Service;

import com.example.InventoryManagementSystem.Entity.OrderManageEntity;
import com.example.InventoryManagementSystem.Entity.ProductManageEntity;
import com.example.InventoryManagementSystem.Entity.User;
import com.example.InventoryManagementSystem.dto.OM_Responsedto;
import com.example.InventoryManagementSystem.dto.OMdto;

import java.util.List;
import java.util.UUID;

public interface OrderManageService {
    OM_Responsedto Create_OM(OMdto new_entry, User checker);

    List<OM_Responsedto> GetAllOM();

    OrderManageEntity GetOMById(UUID id);

    OM_Responsedto UpdateOMById(OMdto newValue, UUID id, User checker);

    void DeleteOMById(UUID id, User checker);

    List<OM_Responsedto> GetAllOrders_of_user_Service(User req);

    // New methods for handling fixed customer ID and duplicate products
    boolean isProductAlreadyOrdered(User user, UUID productId);



    void deleteAllOrdersForUser(User user);

    void Update_Product_Order_Is_Placed(User user);

    void createPDFAndClearOrders(User user);
}