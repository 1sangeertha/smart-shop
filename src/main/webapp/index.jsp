
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Stationary Hub</title>
    <style>
        /* Basic Reset */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        /* Body and General Styles */
        body {
            font-family: Arial, sans-serif;
            background-color: white;
            color: #333;
            line-height: 1.6;
        }

        /* Header Styles */
        header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            background-color: #0066cc; /* Blue for Stationary Hub */
            padding: 20px 30px;
            color: white;
            position: relative;
        }

        /* Logo Styling */
        .logo img {
            height: 80px;
        }

        /* Hero Text Styling */
        .hero-text {
            text-align: center;
            flex-grow: 1;
        }

        .hero-text h1 {
            font-size: 2.5rem;
            font-weight: bold;
            color: white;
            margin-bottom: 10px;
        }

        .hero-text h1 span {
            display: block;
            font-size: 1.8rem;
            color: #ffcc00; /* Yellow for the second part */
        }

        .hero-text hr {
            border: 0;
            border-top: 2px solid white;
            width: 60%;
            margin: 10px auto;
            opacity: 0.5; /* subtle line */
        }

        .hero-text .subheading {
            font-size: 1.2rem;
            font-weight: 400;
            color: #f0f0f0;
            margin-top: 10px;
        }

        /* Authentication Buttons */
        .auth-buttons {
            display: flex;
            align-items: center;
        }

        .auth-buttons a {
            padding: 8px 16px;
            background-color: #ff6600; /* Orange for buttons */
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-weight: bold;
            display: inline-block;
            margin-left: 10px;
        }

        .auth-buttons a:hover {
            background-color: #cc5200; /* Darker orange on hover */
        }

        /* Special Offers Section */
        .product-cards {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
            margin-top: 20px;
            text-align: center
        }

        .product-card {
            text-align: center;
            border: 1px solid #ddd;
            padding: 10px;
            border-radius: 10px;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
        }

        .product-card img {
            width: 100%;
            height: 200px;
            object-fit: cover;
            border-radius: 5px;
        }

        .product-card h3 {
            margin: 10px 0;
            font-size: 1.2rem;
        }

        .product-card p {
            font-size: 1rem;
            color: #777;
        }

        .product-card .btn {
            padding: 8px 15px;
            background-color: #0066cc;
            color: white;
            border-radius: 5px;
            text-decoration: none;
        }

        /* New Products Carousel */
        .new-products {
            margin-top: 40px;
        }

        .new-products h2 {
            text-align: center;
            margin-bottom: 20px;
        }

        .carousel-container {
            display: flex;
            overflow-x: auto;
            scroll-snap-type: x mandatory;
            gap: 20px;
            padding: 20px 0;
        }

        .carousel-item {
            flex: 0 0 auto;
            width: 250px;
            border: 1px solid #ddd;
            border-radius: 10px;
            text-align: center;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
            padding: 10px;
            scroll-snap-align: start;
        }

        .carousel-item img {
            width: 100%;
            height: 200px;
            object-fit: cover;
            border-radius: 5px;
        }

        .carousel-item h3 {
            margin: 10px 0;
            font-size: 1.2rem;
        }

        .carousel-item p {
            font-size: 1rem;
            color: #777;
        }

        .carousel-item .btn {
            padding: 8px 15px;
            background-color: #0066cc;
            color: white;
            border-radius: 5px;
            text-decoration: none;
        }

        /* Footer Styles */
        footer {
            background-color: #f1f1f1;
            padding: 20px;
            text-align: center;
        }

        footer .footer-links a, footer .social-media a {
            margin: 0 10px;
            text-decoration: none;
            color: #333;
        }

        footer .footer-bottom p {
            margin-top: 20px;
            font-size: 0.9rem;
        }

        /* Responsive Styles */
        @media (max-width: 768px) {
            .hero-text h1 {
                font-size: 2rem;
            }

            .hero-text h1 span {
                font-size: 1.4rem;
            }

            .hero-text .subheading {
                font-size: 1rem;
            }

            .product-cards {
                grid-template-columns: 1fr 1fr;
            }

            .carousel-container {
                gap: 10px;
            }

            .carousel-item {
                width: 200px;
            }
        }
        /* Promo Banner */
.promo-banner {
    background: linear-gradient(to right, #ff7e5f, #feb47b);
    color: white;
    text-align: center;
    padding: 40px 20px;
    position: relative;
}

.promo-banner .promo-content {
    max-width: 800px;
    margin: auto;
}

.promo-banner h1 {
    font-size: 2.5rem;
    margin: 0 0 10px;
}

.promo-banner p {
    font-size: 1.2rem;
    margin: 10px 0;
}

.promo-banner .promo-code {
    display: inline-block;
    background-color: white;
    color: #ff7e5f;
    font-weight: bold;
    font-size: 1.5rem;
    padding: 10px 20px;
    border-radius: 5px;
    margin: 15px 0;
}

.promo-banner .btn {
    display: inline-block;
    background-color: #ff5722;
    color: white;
    padding: 10px 20px;
    border-radius: 5px;
    font-size: 1.2rem;
    text-decoration: none;
    margin-top: 20px;
}

.promo-banner .btn:hover {
    background-color: #e64a19;
}
        
    </style>
</head>
<body>

    <!-- Header -->
    <header>
     
        <!-- Logo -->
        <div class="logo">
            <img src="img/logo.png" alt="Stationary Hub Logo">
        </div>
        
        <!-- Hero Text -->
        <div class="hero-text">
            <h1>
                From Cart to Craft
                <span>SmartShop</span>
                <hr>
            </h1>
            <p class="subheading">Where creativity meets functionality</p>
        </div>

        <!-- Authentication Buttons -->
        <div class="auth-buttons">
            <a href="login.jsp">Login</a>
            <a href="register.jsp">Register</a>
            <a href="guide.jsp">Guide</a>
        </div>
    </header>

    <!-- Main Content -->
    <main>
    
    <!-- Banner with Promo Code -->
 
    
        <!-- New Products Carousel -->
        <section class="new-products">
            <h2>New Arrivals</h2>
            <div class="carousel-container">
                <div class="carousel-item">
                    <img src="https://i.pinimg.com/736x/cc/6e/46/cc6e46a90de4c362c169fb04e2a7c023.jpg" alt="Drawing Supplies">
                    <h3>Drawing Supplies</h3>
                    <p>Premium quality, perfect for artists</p>
                </div>
                <div class="carousel-item">
                    <img src="https://i.pinimg.com/474x/1e/e1/bc/1ee1bc26de6fddd175253bc7c7145920.jpg" alt="School Stationery">
                    <h3>School Stationery</h3>
                    <p>Essentials for a successful school year</p>
                </div>
                <div class="carousel-item">
                    <img src="https://i.pinimg.com/474x/2b/7a/f2/2b7af204279d48135a5494bbfb950696.jpg" alt="Drawing Supplies">
                    <h3> writing Supplies</h3>
                    <p>Perfect for creative minds</p>
                </div>
                <div class="carousel-item">
                    <img src="https://i.pinimg.com/474x/c1/b4/74/c1b474854348f3f9da863a3b31459bf8.jpg" alt="Drawing Supplies">
                    <h3>Wooden pens</h3>
                    <p>Premium quality</p>
                </div>
                <div class="carousel-item">
                    <img src="https://i.pinimg.com/474x/7c/a6/1d/7ca61d16736365380366f8cdb385168a.jpg" alt="School Stationery">
                    <h3>Diary</h3>
                    <p>Essentials for a successful year</p>
                </div>
                <div class="carousel-item">
                    <img src="https://i.pinimg.com/474x/b2/33/b7/b233b7abbeaadcf6ca759a71d76c4d35.jpg" alt="Drawing Supplies">
                    <h3>gift cards </h3>
                    <p>Perfect for gifting</p>
                </div>
                 
            </div>
        </section>

        <!-- Special Offers Section -->
        <section class="special-offers">
            <h2 >Special Offers of the Week</h2>
            <div class="product-cards">
                <div class="product-card">
                    <img src="https://image.freepik.com/free-photo/notebook_74190-2720.jpg" alt="Notebooks">
                    <h3>Notebooks on Sale</h3>
                    <p>Up to 25% off on select notebooks</p>
                    <a href="login.jsp" class="btn">Shop Now</a>
                </div>
                <div class="product-card">
                    <img src="https://images-na.ssl-images-amazon.com/images/I/818GCS-TE9L._AC_SL1500_.jpg" alt="Pens">
                    <h3>Premium Pens</h3>
                    <p>Buy 1, Get 1 Free</p>
                    <a href="login.jsp" class="btn">Shop Now</a>
                </div>
                <div class="product-card">
                    <img src="https://i.pinimg.com/474x/02/de/9a/02de9ac896813545b75442c625c82114.jpg" alt="Accessories">
                    <h3>planners and organizers</h3>
                    <p>Discounts on select items</p>
                    <a href="login.jsp" class="btn">Shop Now</a>
                </div>
                
            </div>
        </section>
    </main>

    <!-- Footer -->
    <footer>
        <div class="footer-links">
            <a href="#">About Us</a>
            <a href="#">Contact</a>
            <a href="#">Privacy Policy</a>
        </div>
        <div class="social-media">
            <a href="#">Facebook</a>
            <a href="#">Twitter</a>
            <a href="#">Instagram</a>
        </div>
        <div class="footer-bottom">
            <p>&copy; 2024 Stationary Hub. All rights reserved.</p>
        </div>
    </footer>

</body>
</html>
