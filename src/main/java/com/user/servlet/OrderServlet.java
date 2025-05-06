package com.user.servlet;

import com.DAO.InventoryDAO;
import com.DAO.InventoryDAOImpl;
import com.DAO.OrderDAO;
import com.DAO.OrderDAOImpl;
import com.entity.Cart;
import com.entity.CartItem;
import com.entity.InventoryDtls;
import com.entity.Order;
import com.entity.OrderItem;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/user/order")
public class OrderServlet extends HttpServlet {

    // POST method for placing an order
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String totalBillStr = request.getParameter("totalBill");

        // Validate input fields
        if (name == null || address == null || totalBillStr == null || totalBillStr.trim().isEmpty()) {
            response.sendRedirect("error.jsp?error=MissingFields");
            return;
        }

        double totalBill = Double.parseDouble(totalBillStr.trim());
        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart != null && !cart.getItems().isEmpty()) {
            Order order = new Order();
            order.setNameOfBill(name);
            order.setAddress(address);
            order.setTotalCost(totalBill);

            InventoryDAO inventoryDAO = new InventoryDAOImpl();
            OrderDAO orderDAO = new OrderDAOImpl();
            boolean inventoryUpdateSuccess = true;

            // Loop through cart items and handle inventory updates
            for (CartItem item : cart.getItems()) {
                InventoryDtls product = item.getProduct();
                if (item.getQuantity() > product.getQuantity()) {
                    response.sendRedirect("cart.jsp?error=QuantityExceedsStock");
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

            // Save the order and handle success/failure
            if (inventoryUpdateSuccess && orderDAO.saveOrder(order)) {
                session.removeAttribute("cart");
                response.sendRedirect(request.getContextPath() + "/user/payment_success.jsp");
            } else {
                response.sendRedirect("error.jsp?error=OrderSaveFailed");
            }

        } else {
            response.sendRedirect("cart.jsp?error=EmptyCart");
        }
    }

    // GET method for fetching orders
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // DAO to fetch all orders
        OrderDAO orderDAO = new OrderDAOImpl();
        List<Order> orders = orderDAO.getAllOrders();

        // Debugging log to check if orders are retrieved
        if (orders.isEmpty()) {
            System.out.println("No orders found."); // Debug: No orders
        } else {
            System.out.println("Orders retrieved successfully.");
        }

        // Pass all orders to the JSP for display
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/admin/orders.jsp").forward(request, response); // Forward to orders.jsp
    }
}
