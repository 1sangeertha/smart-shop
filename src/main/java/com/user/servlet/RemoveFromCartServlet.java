package com.user.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.entity.Cart;
import com.entity.CartItem;

@WebServlet("/user/remove_from_cart")
public class RemoveFromCartServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get productId from request
        int productId = Integer.parseInt(request.getParameter("productId"));
        
        // Get the cart from the session (assuming it's a Cart object)
        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        
        // If cart exists, remove the item by productId
        if (cart != null) {
            cart.removeItem(productId);  // Assuming removeItem() is a method in your Cart class
        }
        
        // Update the session
        session.setAttribute("cart", cart);
        
        // Redirect back to the cart page
        response.sendRedirect("view_cart.jsp");
    }
}
