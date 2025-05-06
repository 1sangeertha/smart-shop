////package com.admin.servlet;
////
////import com.DAO.InventoryDAOImpl;
////import com.entity.InventoryDtls;
////import javax.servlet.ServletException;
////import javax.servlet.annotation.MultipartConfig;
////import javax.servlet.annotation.WebServlet;
////import javax.servlet.http.HttpServlet;
////import javax.servlet.http.HttpServletRequest;
////import javax.servlet.http.HttpServletResponse;
////import javax.servlet.http.Part;
////import java.io.File;
////import java.io.IOException;
////
////@WebServlet("/admin/update_inventory")
////@MultipartConfig
////public class UpdateInventory extends HttpServlet {
////    
////    @Override
////    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
////        try {
////            // Retrieve data from form
////            int id = Integer.parseInt(req.getParameter("id"));
////            String name = req.getParameter("name");
////            double price = Double.parseDouble(req.getParameter("price"));
////            String category = req.getParameter("category");
////            int quantity = Integer.parseInt(req.getParameter("quantity"));
////            
////            // Get the uploaded image part
////            Part imagePart = req.getPart("imageUrl");
////            String newImageUrl = null;
////            if (imagePart != null && imagePart.getSize() > 0) {
////                // Only set the new image name if a new image file is uploaded
////                newImageUrl = imagePart.getSubmittedFileName();
////            }
////
////            // Initialize DAO and retrieve the existing inventory item
////            InventoryDAOImpl dao = new InventoryDAOImpl();
////            InventoryDtls inventory = dao.getInventoryById(id);
////
////            // Update inventory fields
////            inventory.setName(name);
////            inventory.setPrice(price);
////            inventory.setCategory(category);
////            inventory.setQuantity(quantity);
////
////            if (newImageUrl != null) {
////                // Update image if a new one is uploaded
////                String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
////                File uploadDir = new File(uploadPath);
////                if (!uploadDir.exists()) uploadDir.mkdir();
////
////                // Save new image file
////                imagePart.write(uploadPath + File.separator + newImageUrl);
////
////                // Set the new image URL in the inventory
////                inventory.setImageUrl(newImageUrl);
////            }
////
////            // Update the inventory item in the database
////            boolean isUpdated = dao.updateInventory(inventory); // Assumes this DAO method exists and returns boolean
////
////            // Redirect or show a success message
////            if (isUpdated) {
////                resp.sendRedirect("all_inventory.jsp");  // Redirect back to the inventory list after successful update
////            } else {
////                resp.getWriter().println("Error: Unable to update inventory item.");
////            }
////
////        } catch (Exception e) {
////            e.printStackTrace();
////            resp.getWriter().println("Error: " + e.getMessage());
////        }
////    }
////}
//
//
//package com.admin.servlet;
//
//import java.io.File;
//import java.io.IOException;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.Part;
//
//import com.DAO.InventoryDAO;
//import com.entity.InventoryDtls;
//
//@WebServlet("/admin/update_inventory")
//public class UpdateInventory extends HttpServlet {
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        int id = Integer.parseInt(request.getParameter("id"));
//        String name = request.getParameter("name");
//        double price = Double.parseDouble(request.getParameter("price"));
//        String category = request.getParameter("category");
//        int quantity = Integer.parseInt(request.getParameter("quantity"));
//        String addedBy = request.getParameter("added_by");
//
//        String imageName = request.getParameter("current_image");
//
//        // If a new image is uploaded
//        Part part = request.getPart("image");
//        if (part != null && part.getSize() > 0) {
//            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
//            File uploadDir = new File(uploadPath);
//            if (!uploadDir.exists()) uploadDir.mkdir();
//
//            imageName = System.currentTimeMillis() + ".jpg";
//            part.write(uploadPath + File.separator + imageName);
//        }
//
//        InventoryDtls item = new InventoryDtls(id, name, price, category, imageName, quantity, addedBy);
//        InventoryDAO dao = new InventoryDAO();
//        dao.updateInventory(item);
//
//        response.sendRedirect("all_inventory.jsp");
//    }
//}
//

package com.admin.servlet;

import com.DAO.InventoryDAOImpl;
import com.entity.InventoryDtls;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;

@WebServlet("/admin/update_inventory")
@MultipartConfig
public class UpdateInventory extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // Retrieve data from form
            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("name");
            double price = Double.parseDouble(req.getParameter("price"));
            String category = req.getParameter("category");
            int quantity = Integer.parseInt(req.getParameter("quantity"));
            
            // Get the uploaded image part
            Part imagePart = req.getPart("imageUrl");
            String newImageUrl = null;
            if (imagePart != null && imagePart.getSize() > 0) {
                // Only set the new image name if a new image file is uploaded
                newImageUrl = imagePart.getSubmittedFileName();
            }

            // Initialize DAO and retrieve the existing inventory item
            InventoryDAOImpl dao = new InventoryDAOImpl();
            InventoryDtls inventory = dao.getInventoryById(id);

            // Update inventory fields
            inventory.setName(name);
            inventory.setPrice(price);
            inventory.setCategory(category);
            inventory.setQuantity(quantity);

            if (newImageUrl != null) {
                // Update image if a new one is uploaded
                String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdir();

                // Save new image file
                imagePart.write(uploadPath + File.separator + newImageUrl);

                // Set the new image URL in the inventory
                inventory.setImage("uploads/" + newImageUrl);  // Store relative path in the database
            }

            // Update the inventory item in the database
            boolean isUpdated = dao.updateInventory(inventory); // Assumes this DAO method exists and returns boolean

            // Redirect or show a success message
            if (isUpdated) {
                resp.sendRedirect("all_inventory.jsp");  // Redirect back to the inventory list after successful update
            } else {
                resp.getWriter().println("Error: Unable to update inventory item.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("Error: " + e.getMessage());
        }
    }
}


