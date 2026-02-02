<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.Order, com.tap.model.OrderItem" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Orders</title>

<link rel="stylesheet" href="css/orderhistory.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">



</head>

<body>

<%
String username = (String) session.getAttribute("username");
List<Order> orders = (List<Order>) request.getAttribute("orders");
%>

<!-- ===== NAVBAR ===== -->
<div class="navbar">
    <div class="logo">Food Connect</div>

    <div class="nav-center">
        <a href="RestaurantsServlet">Restaurants</a>
        <a href="OrderHistoryServlet">Orders</a>
        <a href="help.jsp">Help</a>
    </div>

    <div class="nav-right">
        <a href="cartitem.jsp" class="icon-btn">🛒</a>

        <% if (username != null) { %>
            <span class="user">Hi, <b><%= username %></b></span>
            <a href="LogoutServlet" class="icon-btn">👤</a>
        <% } else { %>
            <a href="login.jsp" class="icon-btn">🔐</a>
        <% } %>
    </div>
</div>

<!-- ===== HEADER ===== -->
<div class="header">
    <h2>📜 My Orders</h2>
    <p>Your previous food adventures</p>
</div>

<div class="container">

<% if (orders == null || orders.isEmpty()) { %>
    <div class="empty">
        🛒 No orders found<br>
        <a href="RestaurantsServlet">Browse Restaurants</a>
    </div>
<% } else {
    for (Order order : orders) { %>

<div class="order-card">
    <div class="order-header">
        <span>Order Detail</span>
        <span><%= order.getOrderDate() %></span>
    </div>

    <% for (OrderItem item : order.getItems()) { %>
        <div class="item">
            <span><%= item.getItemName() %> × <%= item.getQuantity() %></span>
            <span>₹ <%= item.getPrice() * item.getQuantity() %></span>
        </div>
    <% } %>

    <div class="total">
        Total: ₹ <%= order.getTotalAmount() %>
    </div>
</div>

<% } } %>

</div>

</body>
</html>
