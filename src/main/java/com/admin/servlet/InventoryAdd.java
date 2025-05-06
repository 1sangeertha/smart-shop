//////package com.admin.servlet;
//////
//////import java.io.File;
//////import java.io.IOException;
//////import java.sql.Connection;
//////import java.sql.DriverManager;
//////import java.sql.PreparedStatement;
//////import javax.servlet.ServletException;
//////import javax.servlet.annotation.MultipartConfig;
//////import javax.servlet.annotation.WebServlet;
//////import javax.servlet.http.HttpServlet;
//////import javax.servlet.http.HttpServletRequest;
//////import javax.servlet.http.HttpServletResponse;
//////import javax.servlet.http.Part;
//////
//////@WebServlet("/admin/add_inventory")
//////@MultipartConfig
//////public class inventoryAdd extends HttpServlet {
//////
//////    @Override
//////    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//////        try {
//////            // Fetch form parameters
//////            String name = req.getParameter("name");
//////            double price = Double.parseDouble(req.getParameter("price"));
//////            String category = req.getParameter("category");
//////            int quantity = Integer.parseInt(req.getParameter("quantity"));
//////            Part part = req.getPart("imageUrl"); 
//////            String imageUrl = part.getSubmittedFileName();
//////
//////            // Upload path within the project directory
//////            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
//////            File uploadDir = new File(uploadPath);
//////            if (!uploadDir.exists()) uploadDir.mkdirs();  // Ensure the directory exists
//////
//////            // Ensure unique file name to avoid overwriting existing files
//////            String uniqueFileName = System.currentTimeMillis() + "_" + imageUrl;
//////            part.write(uploadPath + File.separator + uniqueFileName);
//////
//////            // Database connection and insertion
//////            Class.forName("com.mysql.cj.jdbc.Driver");
//////            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/stationary", "root", "ravikumar2004");
//////                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO inventory (name, price, category, image_url, quantity) VALUES (?, ?, ?, ?, ?)")) {
//////
//////                stmt.setString(1, name);
//////                stmt.setDouble(2, price);
//////                stmt.setString(3, category);
//////                stmt.setString(4, "uploads/" + uniqueFileName); // Store relative path in the database
//////                stmt.setInt(5, quantity);
//////                stmt.executeUpdate();
//////
//////                resp.getWriter().println("Inventory item added successfully.");
//////            }
//////        } catch (Exception e) {
//////            e.printStackTrace();  // Logging
//////            resp.getWriter().println("An error occurred while adding the inventory item. Please try again.");
//////        }
//////    }
//////}
////
//////@WebServlet("/admin/add_inventory")
//////@MultipartConfig
//////public class inventoryAdd extends HttpServlet {
//////
//////    @Override
//////    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//////        try {
//////            // Fetch form parameters
//////            String name = req.getParameter("name");
//////            double price = Double.parseDouble(req.getParameter("price"));
//////            String category = req.getParameter("category");
//////            int quantity = Integer.parseInt(req.getParameter("quantity"));
//////            Part part = req.getPart("imageUrl"); 
//////            String imageUrl = part.getSubmittedFileName();
//////
//////            // Upload path within the project directory
//////           // String uploadPath = getServletContext().getRealPath("uploads"); 
//////            String uploadPath = getServletContext().getRealPath("uploads");
//////
//////            File uploadDir = new File(uploadPath);
//////            if (!uploadDir.exists()) uploadDir.mkdirs();
//////
//////            // Save the uploaded file in the specified directory
//////            part.write(uploadPath + File.separator + imageUrl);
//////
//////            // Database connection and insertion
//////            Class.forName("com.mysql.cj.jdbc.Driver");
//////            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/stationary", "root", "ravikumar2004");
//////                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO inventory (name, price, category, image_url, quantity) VALUES (?, ?, ?, ?, ?)")) {
//////
//////                stmt.setString(1, name);
//////                stmt.setDouble(2, price);
//////                stmt.setString(3, category);
//////                stmt.setString(4, "uploads/" + imageUrl); // Store relative path in database
//////                stmt.setInt(5, quantity);
//////                stmt.executeUpdate();
//////
//////                resp.getWriter().println("Inventory item added successfully.");
//////            }
//////        } catch (Exception e) {
//////            e.printStackTrace();
//////            resp.getWriter().println("Error: " + e.getMessage());
//////        }
//////    }
//////}
//////@WebServlet("/admin/add_inventory")
//////@MultipartConfig
//////public class inventoryAdd extends HttpServlet {
//////
//////    @Override
//////    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//////        try {
//////            String name = req.getParameter("name");
//////            double price = Double.parseDouble(req.getParameter("price"));
//////            String category = req.getParameter("category");
//////            int quantity = Integer.parseInt(req.getParameter("quantity"));
//////            Part part = req.getPart("imageUrl"); 
//////            String imageUrl = part.getSubmittedFileName();
//////
//////            // Path to save the image
//////            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
//////            File uploadDir = new File(uploadPath);
//////            if (!uploadDir.exists()) uploadDir.mkdir();
//////            part.write(uploadPath + File.separator + imageUrl);
//////
//////            // Database code to save the record
//////            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/stationary", "root", "ravikumar2004");
//////                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO inventory (name, price, category, image_url, quantity) VALUES (?, ?, ?, ?, ?)")) {
//////
//////                stmt.setString(1, name);
//////                stmt.setDouble(2, price);
//////                stmt.setString(3, category);
//////                stmt.setString(4, imageUrl); // Store only the image file name
//////                stmt.setInt(5, quantity);
//////                stmt.executeUpdate();
//////                resp.getWriter().println("Inventory item added successfully.");
//////            }
//////        } catch (Exception e) {
//////            e.printStackTrace();
//////            resp.getWriter().println("Error: " + e.getMessage());
//////        }
//////    }
//////}
////
//////
////
////
////
////
//////package com.admin.servlet;
//////
////// 
//////import java.io.File;
//////import java.io.IOException;
//////import java.util.UUID;
//////
//////import javax.servlet.ServletException;
//////import javax.servlet.annotation.WebServlet;
//////import javax.servlet.http.HttpServlet;
//////import javax.servlet.http.HttpServletRequest;
//////import javax.servlet.http.HttpServletResponse;
//////import javax.servlet.http.Part;
//////
//////import com.DAO.InventoryDAO;
//////
//////@WebServlet("/inventoryAdd")
//////public class inventoryAdd extends HttpServlet {
//////
//////    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//////        // Define the upload path for images
//////        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
//////
//////        // Create the upload directory if it doesn't exist
//////        File uploadDir = new File(uploadPath);
//////        if (!uploadDir.exists()) {
//////            uploadDir.mkdir();
//////        }
//////
//////        // Extract file part from the form data
//////        Part part = request.getPart("image"); // Assuming 'image' is the input name in the form
//////        String imageName = UUID.randomUUID().toString() + ".jpg"; // Unique filename to avoid conflicts
//////
//////        // Save the image to the 'uploads' directory
//////        part.write(uploadPath + File.separator + imageName);
//////
//////        // Extract other product details from the form
//////        String productCode = request.getParameter("productCode");
//////        String productName = request.getParameter("productName");
//////        double price = Double.parseDouble(request.getParameter("price"));
//////        int stock = Integer.parseInt(request.getParameter("stock"));
//////        String category = request.getParameter("category");
//////
//////        // Create a new inventory item
//////        inventoryDtls inventory = new inventoryDtls();
//////        inventory.setProductCode(productCode);
//////        inventory.setProductName(productName);
//////        inventory.setPrice(price);
//////        inventory.setStock(stock);
//////        inventory.setCategory(category);
//////        inventory.setImage(imageName);  // Set the image filename
//////
//////        // Save the inventory item in the database
//////        InventoryDAO dao = new InventoryDAO();
//////        dao.addInventory(inventory);
//////
//////        // Redirect to the inventory list page (or any other page)
//////        response.sendRedirect("all_inventory.jsp");
//////    }
//////}
////
////
////package com.admin.servlet;
////
////import com.admin.dao.InventoryDAO;
////import com.admin.model.InventoryDtls;
////
////import javax.servlet.ServletException;
////import javax.servlet.annotation.WebServlet;
////import javax.servlet.http.*;
////import java.io.File;
////import java.io.IOException;
////import java.util.UUID;
////
////@WebServlet("/inventoryAdd")
////public class InventoryAddServlet extends HttpServlet {
////
////    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
////        // Define the upload path for images
////        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
////
////        // Create the upload directory if it doesn't exist
////        File uploadDir = new File(uploadPath);
////        if (!uploadDir.exists()) {
////            uploadDir.mkdir();
////        }
////
////        // Extract file part from the form data
////        Part part = request.getPart("image"); // Assuming 'image' is the input name in the form
////        String imageName = UUID.randomUUID().toString() + ".jpg"; // Unique filename to avoid conflicts
////
////        // Save the image to the 'uploads' directory
////        part.write(uploadPath + File.separator + imageName);
////
////        // Extract other product details from the form
////        String productCode = request.getParameter("productCode");
////        String productName = request.getParameter("productName");
////        double price = Double.parseDouble(request.getParameter("price"));
////        int stock = Integer.parseInt(request.getParameter("stock"));
////        String category = request.getParameter("category");
////
////        // Create a new inventory item
////        InventoryDtls inventory = new InventoryDtls();
////        inventory.setProductCode(productCode);
////        inventory.setProductName(productName);
////        inventory.setPrice(price);
////        inventory.setStock(stock);
////        inventory.setCategory(category);
////        inventory.setImage(imageName);  // Set the image filename
////
////        // Save the inventory item in the database
////        InventoryDAO dao = new InventoryDAO();
////        dao.addInventory(inventory);
////
////        // Redirect to the inventory list page (or any other page)
////        response.sendRedirect("all_inventory.jsp");
////    }
////}
//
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
//@WebServlet("/admin/add_inventory")
//public class InventoryAdd extends HttpServlet {
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
//        File uploadDir = new File(uploadPath);
//        if (!uploadDir.exists()) uploadDir.mkdir();
//
//        Part part = request.getPart("image");
//        String imageName = System.currentTimeMillis() + ".jpg";
//        part.write(uploadPath + File.separator + imageName);
//
//        String name = request.getParameter("name");
//        double price = Double.parseDouble(request.getParameter("price"));
//        String category = request.getParameter("category");
//        int quantity = Integer.parseInt(request.getParameter("quantity"));
//        String addedBy = request.getParameter("added_by");
//
//        InventoryDtls item = new InventoryDtls(name, price, category, imageName, quantity, addedBy);
//        InventoryDAO dao = new InventoryDAO();
//        dao.addInventory(item);
//
//        response.sendRedirect("all_inventory.jsp");
//    }
//}


package com.admin.servlet;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/admin/add_inventory")
@MultipartConfig
public class InventoryAdd extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // Fetch form parameters
            String name = req.getParameter("name");
            double price = Double.parseDouble(req.getParameter("price"));
            String category = req.getParameter("category");
            int quantity = Integer.parseInt(req.getParameter("quantity"));
            Part part = req.getPart("imageUrl");
            String imageUrl = part.getSubmittedFileName();

            // Upload path within the project directory
            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();  // Ensure the directory exists

            // Ensure unique file name to avoid overwriting existing files
            String uniqueFileName = System.currentTimeMillis() + "_" + imageUrl;
            part.write(uploadPath + File.separator + uniqueFileName);

            // Database connection and insertion
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/stationary", "root", "ravikumar2004");
                 PreparedStatement stmt = conn.prepareStatement("INSERT INTO inventory (name, price, category, image_url, quantity) VALUES (?, ?, ?, ?, ?)")) {

                stmt.setString(1, name);
                stmt.setDouble(2, price);
                stmt.setString(3, category);
                stmt.setString(4, "uploads/" + uniqueFileName); // Store relative path in the database
                stmt.setInt(5, quantity);
                stmt.executeUpdate();

                resp.getWriter().println("Inventory item added successfully.");
            }
        } catch (Exception e) {
            e.printStackTrace();  // Logging
            resp.getWriter().println("An error occurred while adding the inventory item. Please try again.");
        }
    }
}

