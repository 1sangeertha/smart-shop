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
    <title>Confirm Deletion</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .container {
            background-color: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
            width: 400px;
            text-align: center;
        }

        h2 {
            color: #d9534f;
        }

        p {
            font-size: 16px;
            color: #333;
            margin: 10px 0;
        }

        img {
            width: 100px;
            height: 100px;
            object-fit: cover;
            margin-top: 10px;
        }

        button {
            background-color: #d9534f;
            color: white;
            border: none;
            padding: 10px 20px;
            font-size: 16px;
            border-radius: 4px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        button:hover {
            background-color: #c9302c;
        }

        a {
            display: inline-block;
            margin-top: 20px;
            text-decoration: none;
            font-size: 16px;
            color: #5bc0de;
        }

        a:hover {
            color: #31b0d5;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Are you sure you want to delete this inventory item?</h2>

        <!-- Form to confirm deletion -->
        <form action="delete_inventory" method="post">
            <input type="hidden" name="id" value="<%= inventory.getId() %>">

            <!-- Display item details for confirmation -->
            <p><strong>Name:</strong> <%= inventory.getName() %></p>
            <p><strong>Price:</strong> <%= inventory.getPrice() %></p>
            <p><strong>Category:</strong> <%= inventory.getCategory() %></p>
            <p><strong>Quantity:</strong> <%= inventory.getQuantity() %></p>

            <!-- Display image of the item -->
            <p>
                <img src="<%= request.getContextPath() + "/" + inventory.getImage() %>" alt="Item Image" />
            </p>

            <!-- Submit button to confirm deletion -->
            <button type="submit">Yes, Delete</button>
        </form>

        <!-- Link to cancel and go back to inventory list -->
        <a href="all_inventory.jsp">Cancel</a>
    </div>
</body>
</html>
