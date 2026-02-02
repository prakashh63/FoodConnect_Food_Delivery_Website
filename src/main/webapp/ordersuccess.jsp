<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Success | Food Connect</title>
<link rel="stylesheet" href="css/ordersuccess.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">

</head>

<body>

<

<!-- ===== SUCCESS CONTENT ===== -->
<div class="success-wrapper">
    <div class="success-card">
        <h1>🎉 Order Successful!</h1>
        <p>Your delicious food is on the way 🍕</p>

        <!-- 🔒 LOGIC UNCHANGED -->
        <form action="RestaurantsServlet">
            <button class="order-again-btn">Order Again 🍽️</button>
        </form>
    </div>
</div>

</body>
</html>
