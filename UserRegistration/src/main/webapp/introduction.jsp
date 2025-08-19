<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="javax.servlet.http.*, javax.servlet.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Introduction</title>
</head>
<body>
    <h2>Welcome, <%= session.getAttribute("username") %>!</h2>

    <%
        Integer userId = (Integer) session.getAttribute("user_id");
        if (userId == null) {
            response.sendRedirect("login.jsp");
        } else {
            // database and fetching
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/userdb", "root", "your_mysql_password_here");

                String sql = "SELECT * FROM user_intro WHERE user_id=?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                   
    %>
                    <h3>Your Introduction</h3>
                    <table border="1">
                        <tr><td>About Me</td><td><%= rs.getString("about") %></td></tr>
                        <tr><td>Hobbies</td><td><%= rs.getString("hobbies") %></td></tr>
                    </table>
    <%
                } else {
    %>
                    <h3>Please introduce yourself</h3>
                    <form action="saveIntro" method="post">
                        <label>About Me:</label><br>
                        <textarea name="about" rows="4" cols="40"></textarea><br><br>

                        <label>Hobbies:</label><br>
                        <textarea name="hobbies" rows="3" cols="40"></textarea><br><br>

                        <input type="submit" value="Save">
                    </form>
    <%
                }
                conn.close();
            } catch (Exception e) {
                out.println("Error: " + e.getMessage());
            }
        }
    %>
</body>
</html>

