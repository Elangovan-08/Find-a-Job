package src.com.example.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

import src.com.example.dao.UserDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.loginUser(email, password)) {

            HttpSession session = request.getSession();
            session.setAttribute("user", email);

            response.sendRedirect("post-job.jsp");

        } else {
            response.getWriter().println("Invalid Credentials ❌");
        }
    }
}