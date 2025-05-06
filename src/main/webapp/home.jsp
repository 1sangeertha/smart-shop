<%@ page import="java.util.List" %>
<%@ page import="com.entity.InventoryDtls" %>
<%@ page import="com.DAO.InventoryDAOImpl" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Home - Product Listings</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <style>
        body {
            font-family: 'Arial', sans-serif;
            background-color: #f8f9fa;
        }

        .navbar {
            background-color: #007bff;
        }

        .navbar a {
            color: ##ffb6c1 !important;
        }

        .navbar a:hover {
            color: #ffcc00 !important;
        }

        .container {
            margin-top: 30px;
        }

        .card {
            border: none;
            border-radius: 10px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
            transition: transform 0.2s ease-in-out;
        }

        .card:hover {
            transform: translateY(-10px);
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        }

        .card img {
            border-radius: 10px 10px 0 0;
            max-height: 250px;
            object-fit: cover;
        }

        .card-body {
            background-color: #ffffff;
            border-radius: 0 0 10px 10px;
        }

        .alert-info {
            font-size: 1.1rem;
            font-weight: 600;
        }

        .alert-danger {
            background-color: #ffcccc;
            border-color: #ff0000;
        }

        .card-title {
            font-size: 1.2rem;
            font-weight: 600;
        }

        .card-text {
            font-size: 1rem;
            color: #555;
        }

        .btn-primary {
            background-color: #007bff;
            border-color: #007bff;
            transition: background-color 0.3s ease;
        }

        .btn-primary:hover {
            background-color: #0056b3;
            border-color: #0056b3;
        }

        .dropdown-item {
            font-size: 1rem;
            color: #333;
        }

        .dropdown-item:hover {
            background-color: #007bff;
            color: #fff;
        }

        @media (max-width: 767px) {
            .container {
                padding: 0 15px;
            }
        }
    </style>
</head>
<body>

    <!-- Navigation Bar -->
    <nav class="navbar navbar-expand-lg navbar-light">
        <a class="navbar-brand" href="#">Stationary Hub</a>
        <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav">
                <li class="nav-item active">
                    <a class="nav-link" href="#">Home</a>
                </li>
                 
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
                        Categories
                    </a>
                    <div class="dropdown-menu" aria-labelledby="navbarDropdown">
                        <a class="dropdown-item" href="home.jsp?category=All">All Categories</a>
                        <a class="dropdown-item" href="home.jsp?category=Writing Instruments">Writing Instruments</a>
                        <a class="dropdown-item" href="home.jsp?category=Paper Products">Paper Products</a>
                        <a class="dropdown-item" href="home.jsp?category=Office Supplies">Office Supplies</a>
                        <a class="dropdown-item" href="home.jsp?category=Filing and Organization">Filing and Organization</a>
                        <a class="dropdown-item" href="home.jsp?category=Arts%20and%20craft%20supplies">Arts and Craft Supplies</a>
                        </div>
                </li>
            </ul>
        </div>
    </nav>

    <!-- Main Content Area -->
    <div class="container mt-5">
        <h2>Available Products</h2>
        <%
            String selectedCategory = request.getParameter("category");
        %>
        <div class="alert alert-info" role="alert">
            <strong>Showing products for: </strong> 
            <%= (selectedCategory != null && !selectedCategory.equals("All")) ? selectedCategory : "All Categories" %>
        </div>

        <div class="row">
            <%
                InventoryDAOImpl inventoryDAO = new InventoryDAOImpl();
                List<InventoryDtls> productList;

                if (selectedCategory != null && !selectedCategory.equals("All")) {
                    productList = inventoryDAO.getInventoryByCategory(selectedCategory);
                } else {
                    productList = inventoryDAO.getAllInventory();
                }

                for (InventoryDtls product : productList) {
            %>
            <div class="col-md-4 mb-4">
                <div class="card">
                    <img src="<%= request.getContextPath() + "/" + product.getImage() %>" class="card-img-top" alt="<%= product.getName() %>">
                    <div class="card-body">
                        <h5 class="card-title"><%= product.getName() %></h5>
                        <p class="card-text">Price: Rs. <%= product.getPrice() %></p>
                        <p class="card-text">Category: <%= product.getCategory() %></p>
                        <%
                            if (product.getQuantity() == 0) {
                        %>
                        <div class="alert alert-danger" role="alert">Out of Stock</div>
                        <% } else { %>
                        <form action="<%= request.getContextPath() %>/user/add_to_cart" method="post">
                            <input type="hidden" name="productId" value="<%= product.getId() %>">
                            <input type="number" name="quantity" value="1" min="1" max="<%= product.getQuantity() %>" class="form-control mb-2" required>
                            <button type="submit" class="btn btn-primary">Add to Cart</button>
                        </form>
                        <% } %>
                    </div>
                </div>
            </div>
            <% } %>
        </div>
    </div>

    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.0/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>
