//package com.entity;
//
//public class inventoryDtls {
//    private int id;
//    private String name;
//    private double price;
//    private String category;
//    private String imageUrl;
//    private int quantity;
//    private String addedBy;
//
//    // Constructor
//    public inventoryDtls(int id, String name, double price, String category, String imageUrl, int quantity, String addedBy) {
//        this.id = id;
//        this.name = name;
//        this.price = price;
//        this.category = category;
//        this.imageUrl = imageUrl;
//        this.quantity = quantity;
//        this.addedBy = addedBy;
//    }
//
//    // Default constructor
//    public inventoryDtls() {}
//
//    // Getters and setters for each field
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public double getPrice() {
//        return price;
//    }
//
//    public void setPrice(double price) {
//        this.price = price;
//    }
//
//    public String getCategory() {
//        return category;
//    }
//
//    public void setCategory(String category) {
//        this.category = category;
//    }
//
//    public String getImageUrl() {
//        return imageUrl;
//    }
//
//    public void setImageUrl(String imageUrl) {
//        this.imageUrl = imageUrl;
//    }
//
//    public int getQuantity() {
//        return quantity;
//    }
//
//    public void setQuantity(int quantity) {
//        this.quantity = quantity;
//    }
//
//    public String getAddedBy() {
//        return addedBy;
//    }
//
//    public void setAddedBy(String addedBy) {
//        this.addedBy = addedBy;
//    }
//}

 
//package com.entity;
//
//public class inventoryDtls {
//    private int id;
//    private String name;
//    private String addedBy;  // Changed to 'addedBy' as this seems to be the intended field
//    private double price;
//    private int quantity;
//    private String category;
//    private String image;
//
//    // Constructor with all parameters
//    public inventoryDtls(int id, String name, double price, String category, String image, int quantity, String addedBy) {
//        this.id = id;
//        this.name = name;
//        this.price = price;
//        this.category = category;
//        this.image = image;
//        this.quantity = quantity;
//        this.addedBy = addedBy;
//    }
//
//    // Default constructor
//    public inventoryDtls() {}
//
//    // Getters and Setters
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getAddedBy() {
//        return addedBy;  // Renamed to match the 'addedBy' field
//    }
//
//    public void setAddedBy(String addedBy) {
//        this.addedBy = addedBy;  // Renamed to match the 'addedBy' field
//    }
//
//    public double getPrice() {
//        return price;
//    }
//
//    public void setPrice(double price) {
//        this.price = price;
//    }
//
//    public int getQuantity() {
//        return quantity;
//    }
//
//    public void setQuantity(int quantity) {
//        this.quantity = quantity;
//    }
//
//    public String getCategory() {
//        return category;
//    }
//
//    public void setCategory(String category) {
//        this.category = category;
//    }
//
//    public String getImage() {
//        return image;
//    }
//
//    public void setImage(String image) {
//        this.image = image;
//    }
//}



package com.admin.servlet;

public class inventoryDtls {

    private String productCode;
    private String productName;
    private double price;
    private int stock;
    private String category;
    private String image; // The image filename

    // Getters and setters
    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
