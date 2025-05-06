package com.entity;

public class CartItem {
    private InventoryDtls product;
    private int quantity;

    public InventoryDtls getProduct() {
        return product;
    }

    public void setProduct(InventoryDtls product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
