package com.user.servlet;

import java.io.IOException;
import java.sql.Connection;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.DAO.UserDAOImpl;
import com.DB.DBConnect;
import com.entity.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            Connection conn = DBConnect.getInstance().getConn(); // ✅ Correct usage
            UserDAOImpl userDAO = new UserDAOImpl(conn);          // ✅ Use the valid connection
            User user = userDAO.userLogin(email, password);

            if (user != null) {
                req.getSession().setAttribute("user", user);

                if ("admin@gmail.com".equals(user.getEmail())) {
                    resp.sendRedirect(req.getContextPath() + "/admin/home.jsp");
                } else {
                    resp.sendRedirect(req.getContextPath() + "/home.jsp");
                }
            } else {
                req.setAttribute("error", "Invalid email or password.");
                req.getRequestDispatcher("login.jsp").forward(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Something went wrong. Please try again.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}
