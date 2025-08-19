package com.userapp.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                "SELECT user_id FROM users WHERE username=? AND password=?");
            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int userId = rs.getInt("user_id");

                HttpSession session = request.getSession();
                session.setAttribute("userId", userId);

              
                PreparedStatement checkIntro = conn.prepareStatement(
                    "SELECT * FROM introductions WHERE user_id=?");
                checkIntro.setInt(1, userId);
                ResultSet introRs = checkIntro.executeQuery();

                if (introRs.next()) {
                    request.setAttribute("introduction", introRs.getString("introduction"));
                    request.setAttribute("hobbies", introRs.getString("hobbies"));
                    request.getRequestDispatcher("introduction.jsp").forward(request, response);
                } else {
                    response.sendRedirect("introForm.jsp");
                }
            } else {
                response.getWriter().println("Invalid username or password");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Something went wrong!");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
}
