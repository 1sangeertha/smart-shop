
package com.entity;

public class InventoryDtls {
    private int id;
    private String name;
    private double price;
    private String category;
    private String image;
    private int quantity;
    private String addedBy;

    // Default constructor
    public InventoryDtls() {
    }

    // Constructor for creating a new inventory item
    public InventoryDtls(String name, double price, String category, String image, int quantity, String addedBy) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.image = image;
        this.quantity = quantity;
        this.addedBy = addedBy;
    }

    // Constructor for updating an existing inventory item
    public InventoryDtls(int id, String name, double price, String category, String image, int quantity, String addedBy) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.image = image;
        this.quantity = quantity;
        this.addedBy = addedBy;
    }

    // Getter and Setter for ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter and Setter for Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for Price
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Getter and Setter for Category
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Getter and Setter for Image URL
    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    // Getter and Setter for Quantity
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Getter and Setter for Added By
    public String getAddedBy() {
        return addedBy;
    }

    public void setAddedBy(String addedBy) {
        this.addedBy = addedBy;
    }

    @Override
    public String toString() {
        return "InventoryDtls [id=" + id + ", name=" + name + ", price=" + price + ", category=" + category + ", image="
                + image + ", quantity=" + quantity + ", addedBy=" + addedBy + "]";
    }
}
