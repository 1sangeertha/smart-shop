
package com.DAO;

import com.DB.DBConnect;
import com.entity.InventoryDtls;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InventoryDAOImpl implements InventoryDAO {
    
    private Connection con;
    
    // Constructor initializes the database connection
    public InventoryDAOImpl() {
        this.con = DBConnect.getInstance().getConn();
    }

//    @Override
//    public boolean addInventory(InventoryDtls inventory) {
//        String query = "INSERT INTO inventory (name, price, category, image_url, quantity) VALUES (?, ?, ?, ?, ?)";
//        try (PreparedStatement stmt = con.prepareStatement(query)) {
//            stmt.setString(1, inventory.getName());
//            stmt.setDouble(2, inventory.getPrice());
//            stmt.setString(3, inventory.getCategory());
//            stmt.setString(4, inventory.getImage());
//            stmt.setInt(5, inventory.getQuantity());
//            
//            // Execute the insert query
//            int result = stmt.executeUpdate();
//            return result > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }

    @Override
    public List<InventoryDtls> getAllInventory() {
        List<InventoryDtls> inventoryList = new ArrayList<>();
        String query = "SELECT * FROM inventory";
        try (PreparedStatement stmt = con.prepareStatement(query)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                InventoryDtls inventory = new InventoryDtls();
                inventory.setId(rs.getInt("id"));
                inventory.setName(rs.getString("name"));
                inventory.setPrice(rs.getDouble("price"));
                inventory.setCategory(rs.getString("category"));
                inventory.setImage(rs.getString("image_url"));
                inventory.setQuantity(rs.getInt("quantity"));
                inventoryList.add(inventory);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return inventoryList;
    }

    @Override
    public boolean updateInventory(InventoryDtls inventory) {
        String query = "UPDATE inventory SET name = ?, price = ?, category = ?, image_url = ?, quantity = ? WHERE id = ?";
        try (PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setString(1, inventory.getName());
            stmt.setDouble(2, inventory.getPrice());
            stmt.setString(3, inventory.getCategory());
            stmt.setString(4, inventory.getImage());
            stmt.setInt(5, inventory.getQuantity());
            stmt.setInt(6, inventory.getId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteInventory(int id) {
        String query = "DELETE FROM inventory WHERE id = ?";
        try (PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public InventoryDtls getInventoryById(int id) {
        InventoryDtls inventory = null;
        String query = "SELECT * FROM inventory WHERE id = ?";
        try (PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                inventory = new InventoryDtls();
                inventory.setId(rs.getInt("id"));
                inventory.setName(rs.getString("name"));
                inventory.setPrice(rs.getDouble("price"));
                inventory.setCategory(rs.getString("category"));
                inventory.setImage(rs.getString("image_url"));
                inventory.setQuantity(rs.getInt("quantity"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return inventory;
    }

    @Override
    public List<InventoryDtls> getInventoryByCategory(String category) {
        List<InventoryDtls> inventoryList = new ArrayList<>();
        String query = "SELECT * FROM inventory WHERE category = ?";
        try (PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setString(1, category);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                InventoryDtls inventory = new InventoryDtls();
                inventory.setId(rs.getInt("id"));
                inventory.setName(rs.getString("name"));
                inventory.setPrice(rs.getDouble("price"));
                inventory.setCategory(rs.getString("category"));
                inventory.setImage(rs.getString("image_url"));
                inventory.setQuantity(rs.getInt("quantity"));
                inventoryList.add(inventory);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return inventoryList;
    }

    @Override
    public boolean isStockAvailable(int productId, int quantity) {
        String query = "SELECT quantity FROM inventory WHERE id = ?";
        try (PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setInt(1, productId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int currentStock = rs.getInt("quantity");
                    return currentStock >= quantity;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateInventoryQuantity(int productId, int quantityChange) {
        PreparedStatement stmt = null;
        try {
            String query = "UPDATE inventory SET quantity = quantity + ? WHERE id = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, quantityChange); // Add or subtract quantity
            stmt.setInt(2, productId); // Product ID to update

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException closeEx) {
                closeEx.printStackTrace();
            }
        }
    }

}

