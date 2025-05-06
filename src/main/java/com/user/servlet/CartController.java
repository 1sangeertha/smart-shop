//package com.user.servlet;
//
//import java.io.IOException;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//import com.DAO.InventoryDAOImpl;
//import com.entity.Cart;
//import com.entity.CartItem;
//import com.entity.InventoryDtls;
//
//@WebServlet("/user/add_to_cart")
//public class CartController extends HttpServlet {
//
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        // Get product ID and quantity from the request
//        int productId = Integer.parseInt(request.getParameter("productId"));
//        int quantity = Integer.parseInt(request.getParameter("quantity"));
//
//        // Get the product from the database
//        InventoryDAOImpl inventoryDAO = new InventoryDAOImpl();
//        InventoryDtls product = inventoryDAO.getInventoryById(productId);
//
//        // Get the session and the cart
//        HttpSession session = request.getSession();
//        Cart cart = (Cart) session.getAttribute("cart");
//
//        // If cart does not exist, create a new one
//        if (cart == null) {
//            cart = new Cart();
//            session.setAttribute("cart", cart);
//        }
//
//        // Create a new CartItem and add it to the cart
//        CartItem cartItem = new CartItem();
//        cartItem.setProduct(product);
//        cartItem.setQuantity(quantity);
//        cart.addItem(cartItem);
//
//        // Redirect to the view cart page
//        response.sendRedirect("view_cart.jsp");
//    }
// 
//}
 

package com.user.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.DAO.InventoryDAOImpl;
import com.entity.Cart;
import com.entity.CartItem;
import com.entity.InventoryDtls;

@WebServlet("/user/add_to_cart")
public class CartController extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get product ID and quantity from the request
        int productId = Integer.parseInt(request.getParameter("productId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        // Get the product from the database
        InventoryDAOImpl inventoryDAO = new InventoryDAOImpl();
        InventoryDtls product = inventoryDAO.getInventoryById(productId);

        // Get the session and the cart
        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        // If cart does not exist, create a new one
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        // Check if the product is already in the cart
        boolean productExists = false;
        for (CartItem item : cart.getItems()) {
            if (item.getProduct().getId() == productId) {
                // Update the quantity if the product is already in the cart
                item.setQuantity(item.getQuantity() + quantity);
                productExists = true;
                break;
            }
        }

        // If the product does not exist, create a new CartItem
        if (!productExists) {
            CartItem cartItem = new CartItem();
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            cart.addItem(cartItem);
        }

        // Calculate the total amount
        double totalAmount = cart.getTotalAmount();
        session.setAttribute("totalAmount", totalAmount); // Store total in session

        // Redirect to the view cart page
        response.sendRedirect("view_cart.jsp");
    }
}

