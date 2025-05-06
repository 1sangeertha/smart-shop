//package com.user.servlet;
//
//import com.stripe.Stripe;
//import com.stripe.model.checkout.Session;
//import com.stripe.exception.StripeException;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//@WebServlet("/user/payment-success")
//public class PaymentSuccessServlet extends HttpServlet {
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        String sessionId = request.getParameter("session_id");
//
//        if (sessionId != null) {
//            try {
//                Stripe.apiKey = "sk_test_51QJU2QJ1yO6dUSpJKuYfMNqEyJCYBYB69qlV4BWX0jRLKV6z6bTrQ1HfOKWcN5AZgDan2CSUrxl7xu7EmpfLCBTB00dhHwGr2i";
//                Session session = Session.retrieve(sessionId);
//
//                // Handle successful payment logic (e.g., update order status, notify user)
//                response.getWriter().write("Payment Successful! Session ID: " + sessionId);
//            } catch (StripeException e) {
//                e.printStackTrace();
//                response.getWriter().write("Error retrieving Stripe session: " + e.getMessage());
//            }
//        } else {
//            response.getWriter().write("Invalid session ID");
//        }
//    }
//}
