<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>E-Stationery Hub</title>
  <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">

  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
  <style>
    body {
      font-family: 'Arial', sans-serif;
    }
    .top-nav {
      background-color: #222831;
      color: white;
    }
    .top-nav .nav-link {
      color: #eeeeee;
    }
    .navbar-brand {
      color: #00adb5 !important;
      font-weight: bold;
      font-size: 1.5rem;
    }
    .navbar {
      background-color: #393e46;
      padding-left: 10px;
    }
    .navbar-nav .nav-link {
      color: #eeeeee !important;
      font-size: 1.1rem;
    }
    .navbar-nav .nav-link:hover {
      color: #00adb5 !important;
    }
    .dropdown-menu {
      background-color: #eeeeee;
    }
    .dropdown-menu .dropdown-item:hover {
      background-color: #00adb5;
      color: white;
    }
    .form-inline .form-control {
      border-radius: 0;
      background-color: #eeeeee;
      border: none;
    }
    .btn-outline-success {
      color: #00adb5;
      border-color: #00adb5;
    }
    .btn-outline-success:hover {
      background-color: #00adb5;
      color: white;
    }
    .btn-custom {
      color: white;
      background-color: #00adb5;
      border: none;
      margin-left: 10px;
    }
    .btn-custom:hover {
      background-color: #007bff;
    }
  </style>
</head>
<body>

<nav class="top-nav py-2">
  <div class="container">
    <ul class="nav justify-content-end">
      <li class="nav-item">
        <a class="nav-link" href="#"><i class="fas fa-info-circle"></i> About Us</a>
      </li>
      <li class="nav-item">
        <a class="nav-link" href="#"><i class="fas fa-phone"></i> Contact</a>
      </li>
      <li class="nav-item">
        <a class="nav-link" href="#"><i class="fas fa-question-circle"></i> Help & Support</a>
      </li>
    </ul>
  </div>
</nav>
<nav class="navbar navbar-expand-lg navbar-light">
  <div class="container">
    <a class="navbar-brand" href="#"><i class="fas fa-pencil-alt"></i> Stationery Hub</a>
    <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>

    <div class="collapse navbar-collapse" id="navbarNav">
      <ul class="navbar-nav mr-auto">
        <li class="nav-item active">
          <a class="nav-link" href="index.jsp"><i class="fas fa-home"></i> Home <span class="sr-only">(current)</span></a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="#"><i class="fas fa-box"></i> My Orders</a>
        </li>
        <li class="nav-item dropdown">
          <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
            <i class="fas fa-th"></i> Products
          </a>
          <div class="dropdown-menu" aria-labelledby="navbarDropdown">
            <a class="dropdown-item" href="#">Writing Instruments</a>
            <a class="dropdown-item" href="#">Paper Products</a>
            <a class="dropdown-item" href="#">Office Supplies</a>
            <a class="dropdown-item" href="#">Filing and Organization</a>
            <a class="dropdown-item" href="#">Art and Craft Supplies</a>
                        <a class="dropdown-item" href="#">Educational Supplies</a>
          </div>
        </li>
      </ul>

      <form class="form-inline my-2 my-lg-0">
        <input class="form-control mr-sm-2" type="search" placeholder="Search" aria-label="Search">
        <button class="btn btn-outline-success my-2 my-sm-0" type="submit">
          <i class="fas fa-search"></i> Search
        </button>
      </form>
      
      <div class="ml-2">
        <a href="login.jsp" class="btn btn-custom my-2 my-sm-0">
          <i class="fas fa-sign-in-alt"></i> Login</a>
          <a href="register.jsp" class="btn btn-custom my-2 my-sm-0 ml-2">
            <i class="fas fa-user-plus"></i> Register</a>
      </div>
    </div>
  </div>
</nav>

<!-- Bootstrap JS and dependencies -->
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.9.2/dist/umd/popper.min.js"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

</body>
</html>
            
           

