//package com.user.servlet;
//
//import java.io.IOException;
//import org.json.JSONObject;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//import com.razorpay.Payment;
//import com.razorpay.RazorpayClient;
//import com.razorpay.RazorpayException;
//
//@WebServlet("/verify-razorpay-payment")
//public class RazorpayOrderServlet extends HttpServlet {
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        try {
//            String razorpayPaymentId = request.getParameter("razorpay_payment_id");
//            String razorpayOrderId = request.getParameter("razorpay_order_id");
//            String razorpaySignature = request.getParameter("razorpay_signature");
//
//            // Initialize Razorpay client
//            RazorpayClient razorpay = new RazorpayClient("rzp_test_WamhmG4XdC5Xaf", "ZSfYbzdnBCzGYDWH4cQhVgmV");
//
//            // Verify the payment signature
//            Payment payment = razorpay.payments.fetch(razorpayPaymentId);
//            String signature = payment.get("signature").toString();
//
//            // Verify the signature using your secret key
//            if (signature.equals(razorpaySignature)) {
//                // Payment is verified, you can mark the order as successful in your DB
//                response.getWriter().write("Payment verified successfully.");
//            } else {
//                response.getWriter().write("Invalid payment signature.");
//            }
//        } catch (RazorpayException e) {
//            e.printStackTrace();
//            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
//            response.getWriter().write("Payment verification failed.");
//        }
//    }
//}
