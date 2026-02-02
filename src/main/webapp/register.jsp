<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register | Food Connect</title>

<link rel="stylesheet" href="css/register.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">
</head>

<body>

<div class="page-wrapper">
    <div class="register-card glass">
        <h2>Create Account ✨</h2>
        <p>Register to start ordering your favorite food</p>

        <form action="RegisterServlet">
            <div class="input-group">
                <label>Full Name</label>
                <input type="text" name="name" required>
            </div>

            <div class="input-group">
                <label>Email</label>
                <input type="email" name="email" required>
            </div>

            <div class="input-group">
                <label>Mobile Number</label>
                <input type="text" name="number" required>
            </div>

            <div class="input-group">
                <label>Password</label>
                <input type="password" name="password" required>
            </div>

            <button class="primary-btn">Register</button>
        </form>

        <div class="login-link">
            Already have an account?
            <a href="login.jsp">Login</a>
        </div>
    </div>
</div>

</body>
</html>
