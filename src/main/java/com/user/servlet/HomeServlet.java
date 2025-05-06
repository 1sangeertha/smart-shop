package com.user.servlet;

import com.DAO.InventoryDAOImpl;
import com.entity.InventoryDtls;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    private InventoryDAOImpl inventoryDAO;  // Declare the InventoryDAO instance

    @Override
    public void init() {
        // Initialize the DAO (no need to pass connection anymore)
        inventoryDAO = new InventoryDAOImpl();  // Using the default constructor of InventoryDAOImpl
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String category = req.getParameter("category");  // Check if a category is specified
        List<InventoryDtls> inventoryList;

        try {
            if (category != null && !category.isEmpty()) {
                // Fetch inventory by specified category
                inventoryList = inventoryDAO.getInventoryByCategory(category);
            } else {
                // Fetch all inventory items if no category specified
                inventoryList = inventoryDAO.getAllInventory();
            }

            req.setAttribute("inventoryList", inventoryList);  // Set the inventory list in request
            req.getRequestDispatcher("/user/home.jsp").forward(req, resp);  // Forward to home.jsp
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Unable to load inventory items. Please try again.");
            req.getRequestDispatcher("/user/home.jsp").forward(req, resp);
        }
    }
}
