<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Logout Confirmation</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8f9fa;
            margin: 0;
            padding: 0;
            text-align: center; /* Center align for content */
        }

        .container {
            margin-top: 100px; /* Margin from the top */
        }

        .logout-button {
            padding: 10px 20px;
            background-color: #dc3545; /* Red color */
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        /* Modal styles */
        .modal {
            display: none; /* Hidden by default */
            position: fixed; /* Stay in place */
            z-index: 1; /* Sit on top */
            left: 0;
            top: 0;
            width: 100%; /* Full width */
            height: 100%; /* Full height */
            overflow: auto; /* Enable scroll if needed */
            background-color: rgba(0,0,0,0.4); /* Black w/ opacity */
        }

        .modal-content {
            background-color: #fefefe;
            margin: 15% auto; /* 15% from the top and centered */
            padding: 20px;
            border: 1px solid #888;
            width: 300px; /* Could be more or less, depending on screen size */
            text-align: center; /* Center text in modal */
        }

        .modal-button {
            padding: 10px 15px;
            margin: 5px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        .confirm {
            background-color: #dc3545; /* Red color for logout */
            color: white;
        }

        .cancel {
            background-color: #6c757d; /* Gray color for cancel */
            color: white;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Logout Confirmation</h2>
        <button class="logout-button" onclick="showModal()">Logout</button>
    </div>

    <!-- The Modal -->
    <div id="logoutModal" class="modal">
        <div class="modal-content">
            <h4>Confirm Logout</h4>
            <p>Do you really want to log out?</p>
            <button class="modal-button confirm" onclick="confirmLogout()">Logout</button>
            <button class="modal-button cancel" onclick="closeModal()">Cancel</button>
        </div>
    </div>

    <script>
        // Function to show the modal
        function showModal() {
            document.getElementById('logoutModal').style.display = 'block';
        }

        // Function to close the modal
        function closeModal() {
            document.getElementById('logoutModal').style.display = 'none';
        }

        // Function to confirm logout
        function confirmLogout() {
            // Redirect to logout logic or servlet
            window.location.href = 'logoutServlet'; // Replace with your actual logout URL
        }

        // Close the modal when clicking outside of it
        window.onclick = function(event) {
            const modal = document.getElementById('logoutModal');
            if (event.target === modal) {
                closeModal();
            }
        }
    </script>
</body>
</html>
