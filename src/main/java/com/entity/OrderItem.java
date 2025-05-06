//package com.entity;
//
//public class OrderItem {
//    private int productId; // Added productId for inventory management
//    private String itemName;
//    private int quantity;
//
//    // Default constructor
//    public OrderItem() {}
//
//    // Constructor with parameters
//    public OrderItem(int productId, String itemName, int quantity) {
//        this.productId = productId;
//        this.itemName = itemName;
//        this.quantity = quantity;
//    }
//
//    // Getters and setters
//    public int getProductId() {
//        return productId;
//    }
//
//    public void setProductId(int productId) {
//        this.productId = productId;
//    }
//
//    public String getItemName() {
//        return itemName;
//    }
//
//    public void setItemName(String itemName) {
//        this.itemName = itemName;
//    }
//
//    public int getQuantity() {
//        return quantity;
//    }
//
//    public void setQuantity(int quantity) {
//        this.quantity = quantity;
//    }
//}


package com.entity;

public class OrderItem {
    private int id;
    private String itemName;
    private int quantity;

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
