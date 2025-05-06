//package com.admin.servlet;
//
//import com.DAO.OrderDAO;
//import com.DAO.OrderDAOImpl;
//import com.entity.Order;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.IOException;
//import java.sql.SQLException;
//import java.util.List;
//
//@WebServlet("/admin/orders")
//public class OrdersController extends HttpServlet {
//    private OrderDAO orderDAO;
//
//    @Override
//    public void init() throws ServletException {
//        // Initialize the DAO to interact with the database
//        this.orderDAO = new OrderDAOImpl();
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        try {
//            // Fetch all orders from the database
//            List<Order> orders = orderDAO.getAllOrders();  
//            // Set the orders list as a request attribute to be used in JSP
//            request.setAttribute("orders", orders);
//            // Forward the request to the orders JSP page to display the list
//            request.getRequestDispatcher("/admin/orders.jsp").forward(request, response);
//        } catch (SQLException e) {
//            // Handle the SQL error and show an internal server error to the user
//            e.printStackTrace();
//            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to fetch orders.");
//        }
//    }
//}
//
//
//// package com.admin.servlet;
////
////import com.DAO.OrderDAOImpl;
////import com.entity.Order;
////import com.entity.OrderItem;
////import com.entity.User;
////
////import javax.servlet.ServletException;
////import javax.servlet.annotation.WebServlet;
////import javax.servlet.http.*;
////import java.io.IOException;
////import java.sql.SQLException;
////import java.util.List;
////
////@WebServlet("/admin/orders")
////public class OrdersController extends HttpServlet {
////
////    private OrderDAOImpl orderDAOImpl;
////
////    @Override
////    public void init() throws ServletException {
////        // Initialize the DAO for interacting with the database
////        orderDAOImpl = new OrderDAOImpl();
////    }
////
////    @Override
////    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
////        // For now, just redirect to a list of orders.
////        try {
////            List<Order> orders = orderDAOImpl.getAllOrders();  // Method to fetch all orders (this needs to be implemented in OrderDAOImpl)
////            request.setAttribute("orders", orders);
////            request.getRequestDispatcher("/admin/orders.jsp").forward(request, response);  // Forward to orders list page
////        } catch (SQLException e) {
////            // Handle exception
////            e.printStackTrace();
////            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to fetch orders.");
////        }
////    }
////
////    @Override
////    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
////        // Handle order creation
////        try {
////            String userName = request.getParameter("user_name");
////            String shippingAddress = request.getParameter("shipping_address");
////            double totalAmount = Double.parseDouble(request.getParameter("total_amount"));
////            String status = "pending";  // Default status, this can be modified
////
////            // Create a new order object and set the data
////            Order order = new Order();
////            order.setUserName(userName);
////            order.setShippingAddress(shippingAddress);
////            order.setTotalAmount(totalAmount);
////            order.setStatus(status);
////
////            // Add order items (Assume data is sent in request, you can modify as needed)
////            List<OrderItem> orderItems = getOrderItemsFromRequest(request);  // You should implement this to retrieve order items
////            order.setOrderItems(orderItems);
////
////            // Save the order and order items using the DAO
////            orderDAOImpl.addOrder(order);
////
////            // Add each order item
////            for (OrderItem orderItem : orderItems) {
////                orderDAOImpl.addOrderItem(orderItem);
////            }
////
////            // Redirect to the orders list after the order is created
////            response.sendRedirect(request.getContextPath() + "/admin/orders");
////
////        } catch (SQLException e) {
////            // Handle exception
////            e.printStackTrace();
////            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to create order.");
////        }
////    }
////
////    // Helper method to get order items from request parameters
////    private List<OrderItem> getOrderItemsFromRequest(HttpServletRequest request) {
////        // This method should parse the request and create a list of OrderItem objects
////        // Based on your application structure, modify this to retrieve order items as needed
////        // This can involve iterating through parameters or extracting from a form
////        return null;  // Placeholder implementation
////    }
////}
//
