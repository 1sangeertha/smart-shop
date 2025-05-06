package com.admin.servlet;

import com.DAO.InventoryDAOImpl;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/delete_inventory")
public class DeleteInventory extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve the inventory ID from the request and forward to the confirmation page
        int id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("id", id);
        request.getRequestDispatcher("delete_inventory_confirm.jsp?id=" + id).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Retrieve the inventory ID from the form
            int id = Integer.parseInt(request.getParameter("id"));
            
            // Create the DAO instance
            InventoryDAOImpl dao = new InventoryDAOImpl();
            
            // Call the DAO method to delete the item
            boolean success = dao.deleteInventory(id);

            if (success) {
                // If deletion is successful, redirect back to the inventory list
                response.sendRedirect("all_inventory.jsp");
            } else {
                response.getWriter().println("Error deleting inventory item.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
