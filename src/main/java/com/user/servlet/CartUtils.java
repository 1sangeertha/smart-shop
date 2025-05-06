//package com.user.servlet;
//import java.util.List;
//
//import com.entity.CartItem;
//public class CartUtils {
//
//    public static double calculateTotal(List<CartItem> cart) {
//        double totalBill = 0.0;
//        
//        // Loop through the cart and calculate the total bill
//        for (CartItem cartItem : cart) {
//            double productPrice = cartItem.getProduct().getPrice();
//            int quantity = cartItem.getQuantity();
//            totalBill += productPrice * quantity;
//        }
//        
//        return totalBill;
//    }
//}


package com.user.servlet;

import java.util.List;
import com.entity.CartItem;

public class CartUtils {

    // Method to calculate the total amount for all cart items
    public static double calculateTotal(List<CartItem> items) {
        double total = 0.0;
        for (CartItem item : items) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }
        return total;
    }
}
