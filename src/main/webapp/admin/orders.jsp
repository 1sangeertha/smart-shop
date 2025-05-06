<%@ page import="java.util.List" %>
<%@ page import="com.entity.Order" %>
<%@ page import="com.entity.OrderItem" %>
<%@ page import="com.DAO.OrderDAOImpl" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Management</title>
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

        .order-items {
            list-style: none;
            padding: 0;
        }

        .order-items li {
            margin: 5px 0;
        }
    </style>
</head>
<body>
    <h2>Order Management</h2>

    <!-- Displaying the list of all orders -->
    <table> 
        <tr>
            <th>Order ID</th>
            <th>Bill Name</th>
            <th>Address</th>
            <th>Total Cost</th>
            <th>Order Date</th>
            <th>Order Items</th>
            
        </tr>

        <%
        // Initialize the DAO to fetch all orders
        OrderDAOImpl dao = new OrderDAOImpl();
        List<Order> orders = dao.getAllOrders(); 

        // Iterate over each order and display it
        for (Order order : orders) {
        %>
            <tr>
                <td><%= order.getId() %></td>
                <td><%= order.getNameOfBill() %></td>
                <td><%= order.getAddress() %></td>
                <td><%= order.getTotalCost() %></td>
                <td><%= order.getOrderDate() %></td>

                <!-- Display order items -->
                <td>
                    <ul class="order-items">
                        <%
                        // Loop through order items for each order
                        for (OrderItem item : order.getOrderItems()) {
                        %>
                            <li><%= item.getItemName() %> (Quantity: <%= item.getQuantity() %>)</li>
                        <%
                        }
                        %>
                    </ul>
                </td>

                <!-- Actions: Edit and Delete -->
                   
            </tr>
        <% } %>
    </table>

</body>
</html>
