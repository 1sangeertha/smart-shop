<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Stationary Hub</title>

    <!-- Link to Bootstrap CSS -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">

    <!-- Custom Styles for the page -->
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8f9fa;
            margin: 0;
            padding: 0;
        }

        .error-container {
            margin-top: 100px;
            text-align: center;
            padding: 50px;
            background-color: #f44336;
            color: white;
            border-radius: 10px;
        }

        .error-container h1 {
            font-size: 4rem;
        }

        .error-container p {
            font-size: 1.5rem;
        }

        .btn-primary {
            background-color: #007bff;
            border: none;
            color: white;
            font-weight: bold;
            margin-top: 20px;
        }

        .btn-primary:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>

    <!-- Error Message -->
    <div class="container">
        <div class="error-container">
            <h1>Error</h1>
            <p>Sorry, something went wrong. Please try again later.</p>
            
            <!-- Check for error query parameter -->
            <c:if test="${not empty param.error}">
                <p><strong>Error Details: </strong>${param.error}</p>
            </c:if>

            <!-- Go back to home button -->
            <a href="/Stationary_Hub/home.jsp" class="btn btn-primary">Go Back to Home</a>
        </div>
    </div>

</body>
</html>
