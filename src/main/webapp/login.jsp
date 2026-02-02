<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login | Food Connect</title>

<link rel="stylesheet" href="css/login.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">
</head>

<body>

<div class="page-wrapper">
    <div class="login-card glass">
        <h2>Welcome Back 👋</h2>
        <p>Login to continue ordering delicious food</p>

        <form action="LoginServlet" method="post">
            <div class="input-group">
                <label>Email</label>
                <input type="email" name="email" required>
            </div>

            <div class="input-group">
                <label>Password</label>
                <input type="password" name="password" required>
            </div>

            <button class="primary-btn">Login</button>
        </form>

        <div class="login-link">
            Don’t have an account?
            <a href="register.jsp">Register</a>
        </div>
    </div>
</div>

</body>
</html>
