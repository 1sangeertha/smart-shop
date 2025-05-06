package com.user.servlet;

import com.DAO.*;
import com.entity.Cart;
import com.entity.CartItem;
import com.entity.InventoryDtls;
import com.entity.Order;
import com.entity.OrderItem;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/user/payment")
public class PaymentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve form parameters
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String address = request.getParameter("address");
        String paymentMethod = request.getParameter("paymentMethod");

        // Parse total amount
        double totalAmount = 0.0;
        try {
            totalAmount = Double.parseDouble(request.getParameter("totalAmount"));
        } catch (NumberFormatException e) {
            // Handle invalid totalAmount input
            request.setAttribute("errorMessage", "Invalid total amount.");
            request.getRequestDispatcher("/user/checkout.jsp").forward(request, response);
            return;
        }

        // Validate mandatory fields
        if (name == null || name.isEmpty() || email == null || email.isEmpty() ||
            mobile == null || mobile.isEmpty() || address == null || address.isEmpty() ||
            paymentMethod == null || paymentMethod.isEmpty()) {

            request.setAttribute("errorMessage", "All fields must be filled in.");
            request.getRequestDispatcher("/user/checkout.jsp").forward(request, response);
            return;
        }

        // Get the cart from session
        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        // Validate cart is not empty
        if (cart == null || cart.getItems().isEmpty()) {
            request.setAttribute("errorMessage", "Your cart is empty.");
            request.getRequestDispatcher("/user/checkout.jsp").forward(request, response);
            return;
        }

        // Mock payment processing (replace with real payment logic later)
        String paymentStatus = "";
        if ("cashOnDelivery".equals(paymentMethod)) {
            paymentStatus = "Payment pending (Cash on Delivery)";
        } else if ("upi".equals(paymentMethod)) {
            paymentStatus = "Payment successful via UPI";
        } else if ("card".equals(paymentMethod)) {
            paymentStatus = "Payment successful via Card";
        } else {
            paymentStatus = "Invalid payment method.";
        }

        // Proceed to save the order and update inventory if payment is successful or if it's cash on delivery
        if ("Payment successful via UPI".equals(paymentStatus) || "Payment successful via Card".equals(paymentStatus) || "Payment pending (Cash on Delivery)".equals(paymentStatus)) {
            // Create order object and set details
            Order order = new Order();
            order.setNameOfBill(name);
            order.setAddress(address);
            order.setTotalCost(totalAmount);

            // Create DAOs for handling inventory and order saving
            InventoryDAO inventoryDAO = new InventoryDAOImpl();
            OrderDAO orderDAO = new OrderDAOImpl();
            boolean inventoryUpdateSuccess = true;

            // Loop through cart items and handle inventory updates
            for (CartItem item : cart.getItems()) {
                InventoryDtls product = item.getProduct();
                
                // Check if the requested quantity is available in inventory
                if (item.getQuantity() > product.getQuantity()) {
                    request.setAttribute("errorMessage", "Insufficient stock for product: " + product.getName());
                    request.getRequestDispatcher("/user/checkout.jsp").forward(request, response);
                    return;
                }

                // Add items to the order
                OrderItem orderItem = new OrderItem();
                orderItem.setItemName(product.getName());
                orderItem.setQuantity(item.getQuantity());
                order.addOrderItem(orderItem);

                // Update inventory
                boolean isUpdated = inventoryDAO.updateInventoryQuantity(product.getId(), -item.getQuantity());
                if (!isUpdated) {
                    inventoryUpdateSuccess = false;
                    break;
                }
            }

            // Save the order and process the payment if inventory update is successful
            if (inventoryUpdateSuccess && orderDAO.saveOrder(order)) {
                // Remove the cart after the order is placed
                session.removeAttribute("cart");

                // Store payment status and redirect to payment success page
                request.setAttribute("paymentStatus", paymentStatus);
                request.setAttribute("name", name);
                request.setAttribute("totalAmount", totalAmount);
                request.setAttribute("paymentMethod", paymentMethod);
                request.getRequestDispatcher("/user/payment_success.jsp").forward(request, response);
            } else {
                // Handle order saving failure
                request.setAttribute("errorMessage", "Failed to save your order. Please try again.");
                request.getRequestDispatcher("/user/checkout.jsp").forward(request, response);
            }
        } else {
            // If payment failed, redirect to a failure page
            request.setAttribute("errorMessage", "Payment failed. Please try again.");
            request.getRequestDispatcher("/user/checkout.jsp").forward(request, response);
        }
    }
}
