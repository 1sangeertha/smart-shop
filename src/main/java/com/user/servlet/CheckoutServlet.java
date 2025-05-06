package com.user.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.entity.Cart;
import com.entity.CartItem;

@WebServlet("/user/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get the session object from the request
        HttpSession session = request.getSession();

        // Get the cart from the session
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart != null && !cart.getItems().isEmpty()) {
            double totalAmount = 0;

            // Calculate the total amount of the cart
            for (CartItem item : cart.getItems()) {
                totalAmount += item.getProduct().getPrice() * item.getQuantity();
            }

            // Set totalAmount as a request attribute to be used in checkout.jsp
            request.setAttribute("totalAmount", totalAmount);

            // Forward to checkout.jsp to display the checkout page
            request.getRequestDispatcher("/user/checkout.jsp").forward(request, response);
        } else {
            // If the cart is empty, redirect to the cart page
            response.sendRedirect(request.getContextPath() + "/user/cart.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // You can add additional functionality here if needed for POST requests
        doGet(request, response);  // Forward the request to the same processing as GET
    }
}
