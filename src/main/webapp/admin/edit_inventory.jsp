<%@ page import="com.DAO.InventoryDAOImpl" %>
<%@ page import="com.entity.InventoryDtls" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%
    // Retrieve the inventory item by ID
    int id = Integer.parseInt(request.getParameter("id"));
    InventoryDAOImpl dao = new InventoryDAOImpl();
    InventoryDtls inventory = dao.getInventoryById(id);
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Inventory Item</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f9;
            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .container {
            background-color: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            width: 400px;
        }

        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 20px;
        }

        label {
            font-size: 16px;
            color: #555;
            margin-top: 10px;
        }

        input[type="text"],
        input[type="file"],
        input[type="number"],
        select,
        button {
            width: 100%;
            padding: 10px;
            margin-top: 10px;
            font-size: 14px;
            border: 1px solid #ddd;
            border-radius: 4px;
        }

        button {
            background-color: #4CAF50;
            color: white;
            border: none;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        button:hover {
            background-color: #45a049;
        }

        .image-preview {
            margin-top: 10px;
            text-align: center;
        }

        .image-preview img {
            max-width: 100%;
            height: auto;
            border-radius: 5px;
        }

        .form-actions {
            display: flex;
            justify-content: space-between;
            margin-top: 20px;
        }

        .cancel-btn {
            background-color: #f44336;
            color: white;
            padding: 10px 20px;
            font-size: 14px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        .cancel-btn:hover {
            background-color: #e53935;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Edit Inventory Item</h2>
        <!-- Form to edit inventory item -->
        <form action="update_inventory" method="post" enctype="multipart/form-data">
            <input type="hidden" name="id" value="<%= inventory.getId() %>">

            <!-- Name Field -->
            <label for="name">Name:</label>
            <input type="text" name="name" value="<%= inventory.getName() %>" required><br>

            <!-- Price Field -->
            <label for="price">Price:</label>
            <input type="text" name="price" value="<%= inventory.getPrice() %>" required><br>

            <!-- Category Field -->
            <label for="category">Category:</label>
            <select name="category" required>
                <option value="Writing Instruments" <%= "Writing Instruments".equals(inventory.getCategory()) ? "selected" : "" %>>Writing Instruments</option>
                <option value="Paper Products" <%= "Paper Products".equals(inventory.getCategory()) ? "selected" : "" %>>Paper Products</option>
                <option value="Office Supplies" <%= "Office Supplies".equals(inventory.getCategory()) ? "selected" : "" %>>Office Supplies</option>
                <option value="Filing and Organization" <%= "Filing and Organization".equals(inventory.getCategory()) ? "selected" : "" %>>Filing and Organization</option>
                <option value="Arts and craft supplies" <%= "Arts and craft supplies".equals(inventory.getCategory()) ? "selected" : "" %>>Arts and craft supplies</option>
            </select><br>

            <!-- Image Field (optional) -->
            <label for="imageUrl">Image:</label>
            <input type="file" name="imageUrl"><br>

            <!-- Quantity Field -->
            <label for="quantity">Quantity:</label>
            <input type="number" name="quantity" value="<%= inventory.getQuantity() %>" required><br>

            <!-- Current Image Preview (if exists) -->
            <%
                if (inventory.getImage() != null && !inventory.getImage().isEmpty()) {
            %>
                <div class="image-preview">
                    <img src="<%= request.getContextPath() + "/" + inventory.getImage() %>" alt="Current Image" width="150">
                </div>
            <% } %>

            <!-- Submit Button -->
            <button type="submit">Update Item</button>
        </form>

        <!-- Cancel Button (Optional, goes back to the inventory page) -->
        <form action="all_inventory.jsp" method="get">
            <button type="submit" class="cancel-btn">Cancel</button>
        </form>
    </div>
</body>
</html>
