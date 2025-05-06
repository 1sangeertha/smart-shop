//package com.user.servlet;
//
//import com.stripe.Stripe;
//import com.stripe.model.PaymentIntent;
//import com.stripe.param.PaymentIntentCreateParams;
//
//import javax.servlet.*;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.IOException;
//
//@WebServlet("/user/create_payment_intent")
//public class CreatePaymentIntentServlet extends HttpServlet {
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        // Set your Stripe Secret Key (Don't expose this key to the frontend)
//        Stripe.apiKey = "sk_test_51QJU2QJ1yO6dUSpJKuYfMNqEyJCYBYB69qlV4BWX0jRLKV6z6bTrQ1HfOKWcN5AZgDan2CSUrxl7xu7EmpfLCBTB00dhHwGr2i";
//
//        // Get the amount to charge (in cents)
//        String amountStr = request.getParameter("amount");
//        long amount = Long.parseLong(amountStr);
//
//        // Create PaymentIntent using Stripe API
//        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
//            .setAmount(amount) // Amount in cents
//            .setCurrency("inr") // Currency
//            .build();
//
//        try {
//            // Create a PaymentIntent object
//            PaymentIntent paymentIntent = PaymentIntent.create(params);
//
//            // Send the clientSecret to the client-side
//            response.setContentType("application/json");
//            response.getWriter().write("{\"clientSecret\": \"" + paymentIntent.getClientSecret() + "\"}");
//        } catch (Exception e) {
//            e.printStackTrace();
//            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
//            response.getWriter().write("{\"error\": \"An error occurred while processing the payment.\"}");
//        }
//    }
//}
