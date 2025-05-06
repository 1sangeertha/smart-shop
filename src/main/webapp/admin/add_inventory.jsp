<%@ page import="com.entity.InventoryDtls" %>
<%@ page import="com.DAO.InventoryDAOImpl" %>
<%@ page import="java.io.File" %>
<%@ page import="javax.servlet.annotation.MultipartConfig" %>
<%@ page import="javax.servlet.http.Part" %>

<html>
<head>
    <title>Add Inventory</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #f9f9f9;
            color: #333;
        }

        h2 {
            text-align: center;
            margin-top: 20px;
            color: #4CAF50;
        }

        form {
            width: 50%;
            margin: 20px auto;
            padding: 20px;
            background-color: #fff;
            border-radius: 8px;
            box-shadow: 0px 4px 8px rgba(0, 0, 0, 0.1);
        }

        label {
            display: block;
            margin-bottom: 10px;
            font-weight: bold;
        }

        input[type="text"], input[type="number"], input[type="file"], select {
            width: 100%;
            padding: 8px;
            margin-bottom: 15px;
            border: 1px solid #ddd;
            border-radius: 4px;
        }

        button {
            width: 100%;
            padding: 10px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            font-size: 16px;
        }

        button:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
    <h2>Add New Inventory Item</h2>
    <form action="add_inventory" method="post" enctype="multipart/form-data">
        <label>Name:</label>
        <input type="text" name="name" required><br>

        <label>Price:</label>
        <input type="text" name="price" required><br>

        <label>Category:</label>
        <select name="category" required>
            <option value="">Select Category</option>
            <option value="Writing Instruments">Writing Instruments</option>
            <option value="Paper Products">Paper Products</option>
            <option value="Office Supplies">Office Supplies</option>
            <option value="Filing and Organization">Filing and Organization</option>
            <option value="Arts and Craft Supplies">Arts and Craft Supplies</option>
        </select><br>

        <label>Image:</label>
        <input type="file" name="imageUrl" accept="image/*" required><br>

        <label>Quantity:</label>
        <input type="number" name="quantity" required><br>

        <button type="submit">Add Item</button>
    </form>
</body>
</html>
