package com.DAO;

import com.entity.Order;
import com.entity.OrderItem;
import com.DB.DBConnect;
import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OrderDAOImpl implements OrderDAO {

    private Connection con;

    // Constructor to initialize the connection using DBConnect's singleton instance
    public OrderDAOImpl() {
        this.con = DBConnect.getInstance().getConn();  // Use the singleton instance to get the connection
    }

    // Save the order and its order items into the database
    @Override
    public boolean saveOrder(Order order) {
        boolean isOrderSaved = false;
        PreparedStatement psOrder = null;
        PreparedStatement psOrderItems = null;

        try {
            // Use the connection obtained from the singleton instance
            String orderQuery = "INSERT INTO orders (name_of_bill, address, total_cost) VALUES (?, ?, ?)";
            psOrder = con.prepareStatement(orderQuery, Statement.RETURN_GENERATED_KEYS);
            psOrder.setString(1, order.getNameOfBill());
            psOrder.setString(2, order.getAddress());
            psOrder.setDouble(3, order.getTotalCost());
            int affectedRows = psOrder.executeUpdate();

            if (affectedRows > 0) {
                // Get the generated order ID
                ResultSet generatedKeys = psOrder.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int orderId = generatedKeys.getInt(1);

                    // Save order items to the order_items table
                    String orderItemQuery = "INSERT INTO order_items (order_id, item_name, quantity) VALUES (?, ?, ?)";
                    psOrderItems = con.prepareStatement(orderItemQuery);

                    for (OrderItem item : order.getOrderItems()) {
                        psOrderItems.setInt(1, orderId);
                        psOrderItems.setString(2, item.getItemName());
                        psOrderItems.setInt(3, item.getQuantity());
                        psOrderItems.addBatch();
                    }

                    psOrderItems.executeBatch();
                    isOrderSaved = true;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (psOrder != null) psOrder.close();
                if (psOrderItems != null) psOrderItems.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return isOrderSaved;
    }

    // Fetch all orders from the orders table
     
//    public List<Order> getAllOrders() {
//        List<Order> orders = new ArrayList<>();
//        String query = "SELECT * FROM orders";  // No user filtering
//        PreparedStatement stmt = null;
//        ResultSet rs = null;
//
//        try {
//            stmt = con.prepareStatement(query);  // Prepare the query
//            rs = stmt.executeQuery();  // Execute the query
//
//            // Iterate through the result set and map it to Order objects
//            while (rs.next()) {
//                Order order = new Order();
//                order.setId(rs.getInt("order_id"));
//                order.setNameOfBill(rs.getString("name_of_bill"));
//                order.setAddress(rs.getString("address"));
//                order.setTotalCost(rs.getDouble("total_cost"));
//                order.setOrderDate(rs.getTimestamp("order_date"));
//                orders.add(order);  // Add the order to the list
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();  // Handle any SQL errors
//        } finally {
//            // Close the resources to avoid memory leaks
//            try {
//                if (rs != null) rs.close();
//                if (stmt != null) stmt.close();
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//        }
//        
//        return orders;  // Return the list of orders
//
//
//    }
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT o.order_id AS order_id, " +
                       "o.name_of_bill, o.address, o.total_cost, o.order_date, " +
                       "oi.order_item_id AS item_id, oi.item_name, oi.quantity " +
                       "FROM orders o " +
                       "LEFT JOIN order_items oi ON o.order_id = oi.order_id " +
                       "ORDER BY o.order_id";  // Use the updated query
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            stmt = con.prepareStatement(query);  // Prepare the query
            rs = stmt.executeQuery();  // Execute the query

            // Iterate through the result set and map it to Order objects
            while (rs.next()) {
                int orderId = rs.getInt("order_id");

                // Find the order in the list, or create a new one
                Order order = findOrderById(orderId, orders);
                if (order == null) {
                    order = new Order();
                    order.setId(orderId);
                    order.setNameOfBill(rs.getString("name_of_bill"));
                    order.setAddress(rs.getString("address"));
                    order.setTotalCost(rs.getDouble("total_cost"));
                    order.setOrderDate(rs.getTimestamp("order_date"));
                    orders.add(order);  // Add the new order to the list
                }

                // Only create order items if they exist (when the result has an item)
                int itemId = rs.getInt("item_id");
                if (itemId > 0) {  // Check if it's a valid item (not null or 0)
                    OrderItem orderItem = new OrderItem();
                    orderItem.setId(itemId);
                    orderItem.setItemName(rs.getString("item_name"));
                    orderItem.setQuantity(rs.getInt("quantity"));

                    // Add the order item to the order's list of items
                    order.getOrderItems().add(orderItem);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();  // Handle any SQL errors
        } finally {
            // Close the resources to avoid memory leaks
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return orders;  // Return the list of orders with items
    }

    // Helper method to find an existing order by ID (to avoid duplicate orders)
    private Order findOrderById(int orderId, List<Order> orders) {
        for (Order order : orders) {
            if (order.getId() == orderId) {
                return order;
            }
        }
        return null;
    }

}
