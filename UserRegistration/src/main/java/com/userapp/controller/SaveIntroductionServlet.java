package com.userapp.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/saveIntro")
public class SaveIntroductionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        int userId = (int) session.getAttribute("userId");

        String introduction = request.getParameter("introduction");
        String hobbies = request.getParameter("hobbies");

        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO introductions (user_id, introduction, hobbies) VALUES (?, ?, ?)");
            stmt.setInt(1, userId);
            stmt.setString(2, introduction);
            stmt.setString(3, hobbies);
            stmt.executeUpdate();

            request.setAttribute("introduction", introduction);
            request.setAttribute("hobbies", hobbies);
            request.getRequestDispatcher("introduction.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Something went wrong!");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
        request.getRequestDispatcher("introduction.jsp").forward(request, response);
    }
}
