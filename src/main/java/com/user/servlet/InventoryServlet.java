//package com.user.servlet;
//
//import com.DAO.InventoryDAOImpl;
//import com.entity.inventoryDtls;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/inventory")
//public class InventoryServlet extends HttpServlet {
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        try {
//            InventoryDAOImpl inventoryDAO = new InventoryDAOImpl();
//            List<inventoryDtls> inventoryList = inventoryDAO.getAllInventory();
//            request.setAttribute("inventoryList", inventoryList);
//            request.getRequestDispatcher("/user/inventory.jsp").forward(request, response);
//        } catch (Exception e) {
//            e.printStackTrace();
//            response.sendRedirect("error.jsp");
//        }
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        String action = request.getParameter("action");
//
//        try {
//            InventoryDAOImpl inventoryDAO = new InventoryDAOImpl();
//
//            if ("update".equals(action)) {
//                int id = Integer.parseInt(request.getParameter("id"));
//                String name = request.getParameter("name");
//                double price = Double.parseDouble(request.getParameter("price"));
//                String category = request.getParameter("category");
//                String imageUrl = request.getParameter("imageUrl");
//                int quantity = Integer.parseInt(request.getParameter("quantity"));
// inventoryDtls inventory = new inventoryDtls(id, name, price, category, imageUrl, quantity, "admin");
//               
//                boolean success = inventoryDAO.updateInventory(inventory);
//
//                if (success) {
//                    response.sendRedirect("inventory");
//                } else {
//                    response.sendRedirect("error.jsp");
//                }
//            } else if ("delete".equals(action)) {
//                int id = Integer.parseInt(request.getParameter("id"));
//                boolean success = inventoryDAO.deleteInventory(id);
//
//                if (success) {
//                    response.sendRedirect("inventory");
//                } else {
//                    response.sendRedirect("error.jsp");
//                }
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            response.sendRedirect("error.jsp");
//        }
//    }
//}
package com.user.servlet;

import com.DAO.InventoryDAOImpl;
import com.entity.InventoryDtls;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/inventory")
public class InventoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Initialize the DAO and fetch all inventory items
            InventoryDAOImpl inventoryDAO = new InventoryDAOImpl();
            List<InventoryDtls> inventoryList = inventoryDAO.getAllInventory();
            
            // Set inventory list in the request scope for forwarding to the JSP page
            request.setAttribute("inventoryList", inventoryList);
            
            // Forward the request to the inventory.jsp page
            request.getRequestDispatcher("/user/inventory.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp"); // Redirect to error page if something goes wrong
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        try {
            // Initialize the DAO for inventory operations
            InventoryDAOImpl inventoryDAO = new InventoryDAOImpl();

            // Handle 'update' action
            if ("update".equals(action)) {
                // Get form parameters for the updated inventory item
                int id = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                double price = Double.parseDouble(request.getParameter("price"));
                String category = request.getParameter("category");
                String imageUrl = request.getParameter("imageUrl");
                int quantity = Integer.parseInt(request.getParameter("quantity"));

                // Create a new inventory item object with updated data
                InventoryDtls inventory = new InventoryDtls(id, name, price, category, imageUrl, quantity, "admin");

                // Try to update the inventory item in the database
                boolean success = inventoryDAO.updateInventory(inventory);

                // Redirect based on success or failure of the update operation
                if (success) {
                    response.sendRedirect("inventory");
                } else {
                    response.sendRedirect("error.jsp"); // Redirect to error page if update fails
                }

            } 
            // Handle 'delete' action
            else if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                
                // Try to delete the inventory item from the database
                boolean success = inventoryDAO.deleteInventory(id);

                // Redirect based on success or failure of the delete operation
                if (success) {
                    response.sendRedirect("inventory");
                } else {
                    response.sendRedirect("error.jsp"); // Redirect to error page if delete fails
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp"); // Handle unexpected errors
        }
    }
}

