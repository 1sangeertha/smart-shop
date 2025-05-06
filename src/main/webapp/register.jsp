<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Registration</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <style>
        body {
            font-family: 'Arial', sans-serif;
            background: linear-gradient(to right, #6a11cb, #2575fc);
            padding-top: 50px;
        }

        .login-container {
            max-width: 500px;
            margin: 0 auto;
            padding: 30px;
            background-color: #fff;
            box-shadow: 0 0 20px rgba(0, 0, 0, 0.1);
            border-radius: 10px;
        }

        .login-container h3 {
            text-align: center;
            margin-bottom: 20px;
            color: #000000; /* Changed to black */
        }

        .form-label {
            font-weight: bold;
            color: #000000;
        }

        .btn-primary {
            background-color: #800080; /* Purple */
            border-color: #800080; /* Purple */
        }

        .btn-primary:hover {
            background-color: #660066; /* Darker purple on hover */
        }

        .alert {
            margin-bottom: 20px;
        }

        .text-link {
            color: #000000; /* Changed to black */
        }

        .text-link:hover {
            color: #800080; /* Purple on hover */
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="login-container">
            <h3>User Registration</h3>

            <!-- Success message -->
            <c:if test="${not empty succmsg}">
                <div class="alert alert-success text-center">
                    ${succmsg}
                </div>
                <c:remove var="succmsg" scope="session"/>
            </c:if>

            <!-- Error message -->
            <c:if test="${not empty errormsg}">
                <div class="alert alert-danger text-center">
                    ${errormsg}
                </div>
                <c:remove var="errormsg" scope="session"/>
            </c:if>

            <!-- Registration Form -->
            <form action="register" method="post">
                <div class="form-group">
                    <label for="username" class="form-label">Name</label>
                    <input type="text" class="form-control" id="username" name="username" required placeholder="Enter your name">
                </div>
                <div class="form-group">
                    <label for="email" class="form-label">Email</label>
                    <input type="email" class="form-control" id="email" name="email" required placeholder="Enter your email">
                </div>
                <div class="form-group">
                    <label for="phoneno" class="form-label">Phone Number</label>
                    <input type="text" class="form-control" id="phoneno" name="phno" required placeholder="Enter your phone number">
                </div>
                <div class="form-group">
                    <label for="password" class="form-label">Password</label>
                    <input type="password" class="form-control" id="password" name="password" required placeholder="Create a password">
                </div>
                <div class="form-group">
                    <label for="address" class="form-label">Address</label>
                    <input type="text" class="form-control" id="address" name="address" required placeholder="Enter your address">
                </div>
                <button type="submit" class="btn btn-primary btn-block">Register</button>
            </form>

            <p class="text-center mt-3">
                <a href="login.jsp" class="text-link">Already have an account? Login here</a>
            </p>
        </div>
    </div>
</body>
