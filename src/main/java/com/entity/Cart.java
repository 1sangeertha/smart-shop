//package com.entity;
//import java.util.ArrayList;
//import java.util.List;
//
//public class Cart {
//    private List<CartItem> items = new ArrayList<>();
//
//    public void addItem(CartItem item) {
//        items.add(item);
//    }
//
//    public List<CartItem> getItems() {
//        return items;
//    }
//
//    public void removeItem(int productId) {
//        items.removeIf(item -> item.getProduct().getId() == productId);
//    }
//}


package com.entity;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> items = new ArrayList<>();

    // Add item to cart
    public void addItem(CartItem item) {
        items.add(item);
    }

    // Get all items in the cart
    public List<CartItem> getItems() {
        return items;
    }

    // Remove an item from the cart by product ID
    public void removeItem(int productId) {
        items.removeIf(item -> item.getProduct().getId() == productId);
    }

    // Calculate the total amount of the cart
    public double getTotalAmount() {
        double total = 0.0;
        for (CartItem item : items) {
            total += item.getProduct().getPrice() * item.getQuantity(); // price * quantity
        }
        return total;
    }
}
