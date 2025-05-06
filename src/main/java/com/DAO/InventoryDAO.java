
package com.DAO;

import com.entity.InventoryDtls;
import java.util.List;

public interface InventoryDAO {
    
    // Get all inventory items
    List<InventoryDtls> getAllInventory();
    
    // Update a specific inventory item
    boolean updateInventory(InventoryDtls inventory);
    
    // Delete a specific inventory item by ID
    boolean deleteInventory(int id);
    
    // Get an inventory item by its ID
    InventoryDtls getInventoryById(int id);
    
    // Get inventory items filtered by category
    List<InventoryDtls> getInventoryByCategory(String category);
    
	//boolean isStockAvailable(int productId, int quantity);
    boolean isStockAvailable(int productId, int quantity);

    // Update stock quantity for a specific product
    //boolean updateStockQuantity(int productId, int quantityChange);

	boolean updateInventoryQuantity(int productId, int quantityChange);
}



 
//
//package com.DAO;
//
//import com.entity.inventoryDtls;
//import java.util.List;

//public interface InventoryDAO {
//
//    // 1. Add a new inventory item
//  //  boolean addInventory(inventoryDtls inventory);
//
//    // 2. Update an existing inventory item
//    boolean updateInventory(inventoryDtls inventory);
//
//    // 3. Delete an inventory item by ID
//    boolean deleteInventory(int id);
//
//    // 4. Get an inventory item by its ID
//    inventoryDtls getInventoryById(int id);
//
//    // 5. Get all inventory items
//    List<inventoryDtls> getAllInventory();
//
//    // 6. Get inventory items by category
//    List<inventoryDtls> getInventoryByCategory(String category);
//
//    // 7. Check if the requested quantity of an inventory item is available
//    boolean checkInventoryQuantity(int id, int requestedQuantity);
//
//    // 8. Update the quantity of an inventory item after purchase
//    boolean updateInventoryQuantity(int id, int newQuantity);
//}
