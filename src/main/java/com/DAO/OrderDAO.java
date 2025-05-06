//package com.DAO;
//
//import com.DB.DBConnect;
//import com.entity.Order;
//import com.entity.OrderItem;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//
//public class OrderDAO {
//    private Connection con;
//
//    public OrderDAO() {
//        this.con = DBConnect.getInstance().getConn(); // Use singleton instance for connection
//    }
//
//    // Method to save an order
////    public boolean saveOrder(Order order) {
////        PreparedStatement orderStmt = null;
////        PreparedStatement itemStmt = null;
////        boolean isOrderSaved = false;
////
////        try {
////            con.setAutoCommit(false); // Start transaction
////
////            // Insert order details
////            String orderQuery = "INSERT INTO orders (name_of_bill, address, total_cost, order_date) VALUES (?, ?, ?, CURRENT_TIMESTAMP)";
////            orderStmt = con.prepareStatement(orderQuery, PreparedStatement.RETURN_GENERATED_KEYS);
////            orderStmt.setString(1, order.getNameOfBill());
////            orderStmt.setString(2, order.getAddress());
////            orderStmt.setDouble(3, order.getTotalCost());
////            int affectedRows = orderStmt.executeUpdate();
////
////            if (affectedRows == 0) {
////                throw new SQLException("Creating order failed, no rows affected.");
////            }
////
////            // Get generated order ID
////            int orderId;
////            try (ResultSet generatedKeys = orderStmt.getGeneratedKeys()) {
////                if (generatedKeys.next()) {
////                    orderId = generatedKeys.getInt(1);
////                } else {
////                    throw new SQLException("Creating order failed, no ID obtained.");
////                }
////            }
////
////            // Insert order items
////            String itemQuery = "INSERT INTO order_items (order_id, item_name, quantity) VALUES (?, ?, ?)";
////            itemStmt = con.prepareStatement(itemQuery);
////
////            for (OrderItem item : order.getOrderItems()) {
////                itemStmt.setInt(1, orderId);
////                itemStmt.setString(2, item.getItemName());
////                itemStmt.setInt(3, item.getQuantity());
////                itemStmt.addBatch();
////            }
////            itemStmt.executeBatch();
////
////            // Now, update inventory for each item
////            for (OrderItem item : order.getOrderItems()) {
////                boolean inventoryUpdated = updateInventoryQuantity(item.getProductId(), -item.getQuantity());
////                if (!inventoryUpdated) {
////                    con.rollback(); // Rollback if inventory update fails
////                    return false;
////                }
////            }
////
////            con.commit(); // Commit the transaction
////            isOrderSaved = true;
////
////        } catch (SQLException e) {
////            try {
////                con.rollback(); // Rollback on failure
////            } catch (SQLException rollbackEx) {
////                rollbackEx.printStackTrace();
////            }
////            e.printStackTrace();
////        } finally {
////            try {
////                if (orderStmt != null) orderStmt.close();
////                if (itemStmt != null) itemStmt.close();
////                con.setAutoCommit(true); // Reset auto-commit mode
////            } catch (SQLException closeEx) {
////                closeEx.printStackTrace();
////            }
////        }
////
////        return isOrderSaved;
////    }
//    
//    
//    public boolean saveOrder(Order order) {
//        PreparedStatement orderStmt = null;
//        PreparedStatement itemStmt = null;
//        boolean isOrderSaved = false;
//
//        try {
//            con.setAutoCommit(false); // Start transaction
//
//            // Insert order details
//            String orderQuery = "INSERT INTO orders (name_of_bill, address, total_cost, order_date) VALUES (?, ?, ?, CURRENT_TIMESTAMP)";
//            orderStmt = con.prepareStatement(orderQuery, PreparedStatement.RETURN_GENERATED_KEYS);
//            orderStmt.setString(1, order.getNameOfBill());
//            orderStmt.setString(2, order.getAddress());
//            orderStmt.setDouble(3, order.getTotalCost());
//            int affectedRows = orderStmt.executeUpdate();
//
//            if (affectedRows == 0) {
//                throw new SQLException("Creating order failed, no rows affected.");
//            }
//
//            // Get generated order ID
//            int orderId;
//            try (ResultSet generatedKeys = orderStmt.getGeneratedKeys()) {
//                if (generatedKeys.next()) {
//                    orderId = generatedKeys.getInt(1);
//                } else {
//                    throw new SQLException("Creating order failed, no ID obtained.");
//                }
//            }
//
//            // Insert order items
//            String itemQuery = "INSERT INTO order_items (order_id, item_name, quantity) VALUES (?, ?, ?)";
//            itemStmt = con.prepareStatement(itemQuery);
//
//            for (OrderItem item : order.getOrderItems()) {
//                itemStmt.setInt(1, orderId);
//                itemStmt.setString(2, item.getItemName());
//                itemStmt.setInt(3, item.getQuantity());
//                itemStmt.addBatch();
//            }
//            itemStmt.executeBatch();
//
//            // Now, update inventory for each item
//            for (OrderItem item : order.getOrderItems()) {
//                boolean inventoryUpdated = updateInventoryQuantity(item.getProductId(), -item.getQuantity());
//                if (!inventoryUpdated) {
//                    System.out.println("Failed to update inventory for product ID: " + item.getProductId());
//                    con.rollback(); // Rollback if inventory update fails
//                    return false;
//                }
//            }
//
//            con.commit(); // Commit the transaction
//            isOrderSaved = true;
//
//        } catch (SQLException e) {
//            // Log the error with detailed information
//            System.out.println("Error while saving order: " + e.getMessage());
//            try {
//                con.rollback(); // Rollback on failure
//            } catch (SQLException rollbackEx) {
//                rollbackEx.printStackTrace();
//            }
//        } finally {
//            try {
//                if (orderStmt != null) orderStmt.close();
//                if (itemStmt != null) itemStmt.close();
//                con.setAutoCommit(true); // Reset auto-commit mode
//            } catch (SQLException closeEx) {
//                closeEx.printStackTrace();
//            }
//        }
//
//        return isOrderSaved;
//    }
//
//
//    // Method to fetch all orders
//    public List<Order> getAllOrders() {
//        List<Order> orders = new ArrayList<>();
//        String query = "SELECT * FROM orders";
//
//        try (PreparedStatement stmt = con.prepareStatement(query);
//             ResultSet rs = stmt.executeQuery()) {
//
//            while (rs.next()) {
//                Order order = new Order();
//                order.setId(rs.getInt("id"));
//                order.setNameOfBill(rs.getString("name_of_bill"));
//                order.setAddress(rs.getString("address"));
//                order.setTotalCost(rs.getDouble("total_cost"));
//                order.setOrderDate(rs.getTimestamp("order_date"));
//
//                // Fetch order items
//                String itemQuery = "SELECT * FROM order_items WHERE order_id = ?";
//                try (PreparedStatement itemStmt = con.prepareStatement(itemQuery)) {
//                    itemStmt.setInt(1, order.getId());
//                    try (ResultSet itemRs = itemStmt.executeQuery()) {
//                        List<OrderItem> orderItems = new ArrayList<>();
//                        while (itemRs.next()) {
//                            OrderItem orderItem = new OrderItem();
//                            orderItem.setItemName(itemRs.getString("item_name"));
//                            orderItem.setQuantity(itemRs.getInt("quantity"));
//                            orderItems.add(orderItem);
//                        }
//                        order.setOrderItems(orderItems);
//                    }
//                }
//
//                orders.add(order);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return orders;
//    }
//
//    // Method to update inventory quantity
//    public boolean updateInventoryQuantity(int productId, int quantityChange) {
//        PreparedStatement stmt = null;
//
//        try {
//            String query = "UPDATE inventory SET quantity = quantity + ? WHERE id = ?";
//            stmt = con.prepareStatement(query);
//            stmt.setInt(1, quantityChange);
//            stmt.setInt(2, productId);
//
//            return stmt.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//
//        } finally {
//            try {
//                if (stmt != null) stmt.close();
//            } catch (SQLException closeEx) {
//                closeEx.printStackTrace();
//            }
//        }
//    }
//}


package com.DAO;

import com.entity.Order;
import java.util.List;

public interface OrderDAO {
    boolean saveOrder(Order order); // Save the order to the database
    List<Order> getAllOrders(); // Fetch all orders from the database
}
