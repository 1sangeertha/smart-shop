package com.user.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.entity.User;
import com.DAO.UserDAOImpl;
import com.DB.DBConnect;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String name = request.getParameter("username");
            String email = request.getParameter("email");
            String phno = request.getParameter("phno");
            String password = request.getParameter("password");
            String address = request.getParameter("address");

            User us = new User();
            us.setName(name);
            us.setEmail(email);
            us.setPhono(phno);
            us.setPassword(password);
            us.setAddress(address);

            // ✅ Use singleton DBConnect instance
            UserDAOImpl dao = new UserDAOImpl(DBConnect.getInstance().getConn());
            boolean isRegistered = dao.userRegister(us);

            if (isRegistered) {
                request.getSession().setAttribute("succmsg", "Registration successful!");
            } else {
                request.getSession().setAttribute("errormsg", "Registration failed. Please try again.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("errormsg", "An error occurred during registration: " + e.getMessage());
        } finally {
            response.sendRedirect("register.jsp");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("register.jsp");
    }
}
