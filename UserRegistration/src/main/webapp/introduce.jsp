<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Go Ahead, Introduce Yourself</title>
</head>
<body>
    <h2>Introduce Yourself</h2>
    <form action="IntroductionServlet" method="post">
        <label>About Me:</label><br>
        <textarea name="introduction" rows="5" cols="40" required></textarea><br><br>

        <label>Hobbies:</label><br>
        <textarea name="hobbies" rows="5" cols="40" required></textarea><br><br>

        <input type="submit" value="Save">
    </form>
</body>
</html>