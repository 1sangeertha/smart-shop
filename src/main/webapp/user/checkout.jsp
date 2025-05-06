<%@ page import="java.util.UUID" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <h2>Checkout</h2>
        <form action="<%= request.getContextPath() %>/user/payment" method="post" id="checkoutForm">
            <!-- Full Name -->
            <div class="form-group">
                <label for="name">Full Name</label>
                <input type="text" class="form-control" id="name" name="name" required>
            </div>

            <!-- Email -->
            <div class="form-group">
                <label for="email">Email</label>
                <input type="email" class="form-control" id="email" name="email" required>
            </div>

            <!-- Mobile Number -->
            <div class="form-group">
                <label for="mobile">Mobile Number</label>
                <input type="tel" class="form-control" id="mobile" name="mobile" pattern="[0-9]{10}" required>
            </div>

            <!-- Shipping Address -->
            <div class="form-group">
                <label for="address">Shipping Address</label>
                <textarea class="form-control" id="address" name="address" rows="3" required></textarea>
            </div>

            <!-- Total Amount -->
            <div class="form-group">
                <label for="totalAmount">Total Amount</label>
                <input type="text" class="form-control" id="totalAmount" name="totalAmount" 
                       value="<%= request.getAttribute("totalAmount") != null ? request.getAttribute("totalAmount") : 0 %>" readonly>
            </div>

            <!-- Payment Method -->
            <div class="form-group">
                <label for="paymentMethod">Payment Method</label>
                <select class="form-control" id="paymentMethod" name="paymentMethod" required>
                    <option value="">Choose...</option>
                    <option value="cashOnDelivery">Cash on Delivery</option>
                    <option value="upi">UPI</option>
                    <option value="card">Card</option>
                </select>
            </div>

            <!-- UPI Section -->
            <div id="upiSection" class="payment-section" style="display: none;">
                <h5>UPI Payment</h5>
                <p>Scan this QR code to pay:</p>
                <img src="https://api.qrserver.com/v1/create-qr-code/?data=<%= request.getAttribute("paymentLink") %>&size=200x200" alt="QR Code" class="img-fluid">
            </div>

            <!-- Card Section -->
            <div id="cardSection" class="payment-section" style="display: none;">
                <h5>Card Payment</h5>
                <div class="form-group">
                    <label for="cardNumber">Card Number</label>
                    <input type="text" class="form-control" id="cardNumber" name="cardNumber" pattern="[0-9]{16}" required>
                </div>
                <div class="form-group">
                    <label for="cardHolderName">Name on Card</label>
                    <input type="text" class="form-control" id="cardHolderName" name="cardHolderName" required>
                </div>
                <div class="form-group">
                    <label for="expiryDate">Expiry Date</label>
                    <input type="month" class="form-control" id="expiryDate" name="expiryDate" required>
                </div>
                <div class="form-group">
                    <label for="cvv">CVV</label>
                    <input type="password" class="form-control" id="cvv" name="cvv" pattern="[0-9]{3}" required>
                </div>
            </div>

            <button type="submit" class="btn btn-primary">Proceed to Payment</button>
        </form>
    </div>

    <script>
        // Show/hide payment sections based on selected method
        document.getElementById("paymentMethod").addEventListener("change", function () {
    let upiSection = document.getElementById("upiSection");
    let cardSection = document.getElementById("cardSection");
    let paymentMethod = this.value;

    // Reset visibility and disable fields
    upiSection.style.display = "none";
    cardSection.style.display = "none";
    document.querySelectorAll("#upiSection input, #cardSection input").forEach(input => {
        input.required = false; // Disable validation for hidden fields
    });

    // Enable and show relevant fields
    if (paymentMethod === "upi") {
        upiSection.style.display = "block";
        document.querySelectorAll("#upiSection input").forEach(input => {
            input.required = true; // Enable validation for UPI fields
        });
    } else if (paymentMethod === "card") {
        cardSection.style.display = "block";
        document.querySelectorAll("#cardSection input").forEach(input => {
            input.required = true; // Enable validation for Card fields
        });
    }
});

    </script>
</body>
</html>
