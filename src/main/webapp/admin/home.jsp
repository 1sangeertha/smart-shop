<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Home</title>
    <!-- Include Font Awesome for icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <style>
        /* General Body and Font Settings */
        body {
            font-family: 'Arial', sans-serif;
            background-color: #f9f9f9;
            margin: 0;
            padding: 0;
        }

        /* Container for overall page */
        .container {
            max-width: 1200px;
            margin: 20px auto;
            padding: 20px;
            background-color: #fff;
            border-radius: 10px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
        }

        /* Heading Styling */
        h2 {
            text-align: center;
            color: #333;
            font-size: 28px;
            margin-bottom: 30px;
            text-transform: uppercase;
            letter-spacing: 1.2px;
        }

        /* Card grid layout */
        .card-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr); /* Two cards per row */
            gap: 20px;
            justify-items: center;
        }

        /* Styling for each card */
        .card {
            background-color: #fdfdfd;
            border-radius: 10px;
            box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
            text-decoration: none;
            transition: transform 0.3s ease, box-shadow 0.3s ease;
            overflow: hidden;
            width: 300px; /* Fixed width for medium size */
            height: 200px; /* Fixed height for medium size */
        }

        .card:hover {
            transform: translateY(-8px);
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);
        }

        .card-body {
            padding: 20px;
            text-align: center;
        }

        .card i {
            font-size: 40px; /* Adjusted icon size */
            color: #4CAF50;
            margin-bottom: 10px;
            transition: color 0.3s;
        }

        .card:hover i {
            color: #388E3C;
        }

        .card span {
            font-size: 16px; /* Adjusted font size */
            font-weight: bold;
            color: #333;
            text-transform: capitalize;
            display: block;
            margin-top: 10px;
        }

        /* Navbar and Card Grid responsive settings */
        @media (max-width: 768px) {
            .card-grid {
                grid-template-columns: 1fr; /* One card per row on smaller screens */
            }

            .card {
                width: 80%; /* Reduce card width for smaller screens */
            }

            h2 {
                font-size: 24px;
            }
        }
    </style>
</head>
<body>

    <div class="container">
        <h2>Welcome Admin</h2>

        <div class="card-grid">
            <!-- Add Inventory Card -->
            <a href="add_inventory.jsp" class="card">
                <div class="card-body">
                    <i class="fas fa-plus"></i>
                    <span>Add Inventory</span>
                </div>
            </a>

            <!-- View All Inventory Card -->
            <a href="all_inventory.jsp" class="card">
                <div class="card-body">
                    <i class="fas fa-box"></i>
                    <span>All Inventory</span>
                </div>
            </a>

            <!-- Order List Card -->
            <a href="orders.jsp" class="card">
                <div class="card-body">
                    <i class="fas fa-list"></i>
                    <span>Order List</span>
                </div>
            </a>

            <!-- Logout Card -->
            <a href="/Stationary-Hub/admin/logoutServlet" class="card">
                <div class="card-body">
                    <i class="fas fa-sign-out-alt"></i>
                    <span>Logout</span>
                </div>
            </a>
        </div>
    </div>

    <!-- Uncomment footer if needed -->
    <!-- <%@ include file="footer.jsp" %> -->
</body>
</html>
