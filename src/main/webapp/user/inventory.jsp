<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Inventory</title>
    <link rel="stylesheet" href="/resources/css/style.css">
</head>
<body>

 
<%@ include file="navbar_user.jsp" %>

<div class="container">
    <h2>All Products</h2>

    <div class="category-filter">
        <form action="inventory" method="get">
            <label for="category">Filter by Category:</label>
            <select name="category" id="category">
                <option value="">All Categories</option>
                <!-- Add your categories here -->
                <option value="electronics">Electronics</option>
                <option value="clothing">Clothing</option>
            </select>
            <button type="submit">Filter</button>
        </form>
    </div>

    <div class="product-grid">
        <c:forEach var="product" items="${products}">
            <div class="product-card">
                <img src="${product.image}" alt="${product.name}">
                <h3>${product.name}</h3>
                <p>Category: ${product.category}</p>
                <p>Price: ${product.price}</p>
                <p>Available Quantity: ${product.quantity}</p>

                <!-- Add to cart form -->
                <form action="CartServlet" method="post">
                    <input type="hidden" name="productId" value="${product.id}">
                    <input type="number" name="quantity" min="1" max="${product.quantity}" required>
                    <button type="submit">Add to Cart</button>
                </form>
            </div>
        </c:forEach>
    </div>
</div>
<%@ include file="footer_user.jsp" %>

</body>
</html>
