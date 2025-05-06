<%@ page import="java.util.List" %>
<%@ page import="com.entity.InventoryDtls" %>
<%@ page import="com.DAO.InventoryDAOImpl" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inventory Management</title>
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

        table {
            width: 80%;
            margin: 20px auto;
            border-collapse: collapse;
            box-shadow: 0px 4px 8px rgba(0, 0, 0, 0.1);
        }

        th, td {
            padding: 12px 15px;
            border: 1px solid #ddd;
            text-align: left;
        }

        th {
            background-color: #f2f2f2;
            color: #4CAF50;
        }

        td {
            background-color: #fff;
        }

        img {
            width: 100px;
            height: 100px;
            object-fit: cover;
        }

        a {
            text-decoration: none;
            padding: 8px 12px;
            border-radius: 4px;
            font-weight: bold;
            display: inline-block;
            margin: 5px;
        }

        .edit-btn {
            background-color: #007bff;
            color: white;
            border: 1px solid #0056b3;
            transition: background-color 0.3s;
        }

        .edit-btn:hover {
            background-color: #0056b3;
        }

        .delete-btn {
            background-color: #dc3545;
            color: white;
            border: 1px solid #c82333;
            transition: background-color 0.3s;
        }

        .delete-btn:hover {
            background-color: #c82333;
        }
    </style>
</head>
<body>
    <h2>Inventory Management</h2>

    <!-- Displaying the list of all inventory items -->
    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Price</th>
            <th>Category</th>
            <th>Quantity</th>
            <th>Image</th>
            <th>Action</th>
        </tr>

        <%
        // Initialize the DAO to fetch all inventory items
        InventoryDAOImpl dao = new InventoryDAOImpl();
        List<InventoryDtls> inventoryList = dao.getAllInventory();
        for (InventoryDtls item : inventoryList) {
        %>
            <tr>
                <td><%= item.getId() %></td>
                <td><%= item.getName() %></td>
                <td><%= item.getPrice() %></td>
                <td><%= item.getCategory() %></td>
                <td><%= item.getQuantity() %></td>

                <!-- Display image from the image URL -->
                <td><img src="<%= request.getContextPath() + "/uploads/" + item.getImage() %>" alt="Item Image" width="100" height="100" /></td>

                <td>
                    <!-- Action links for editing and deleting -->
                    <a href="edit_inventory.jsp?id=<%= item.getId() %>" class="edit-btn">Edit</a>
                    
                    <!-- Form for deleting the inventory item -->
                    <form action="delete_inventory" method="get" style="display:inline;">
                        <input type="hidden" name="id" value="<%= item.getId() %>">
                        <button type="submit" class="delete-btn">Delete</button>
                    </form>
                </td>
            </tr>
        <% } %>
    </table>

</body>
</html>
