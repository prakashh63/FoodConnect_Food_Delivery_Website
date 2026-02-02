<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.Cart, com.tap.model.CartItem" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Cart | Food Connect</title>

<link rel="stylesheet" href="css/catitem.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">
</head>

<body>

<%
    String username = (String) session.getAttribute("username");
    Cart cart = (Cart) session.getAttribute("cart");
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
            <a href="login.jsp" class="icon-btn">👤</a>
        <% } %>
    </div>
</div>

<% if (cart == null || cart.getItems().isEmpty()) { %>

    <div class="page-wrapper">
        <div class="empty">
            🛒 Your cart is empty <br><br>
            <a href="RestaurantsServlet" class="primary-btn">
                Browse Restaurants
            </a>
        </div>
    </div>

<% } else {
    double total = 0;
%>

<div class="cart-container glass">
    <h2 class="cart-title">🛍️ My Cart</h2>

    <% for (CartItem item : cart.getItems().values()) {
        total += item.getSubtotal();
    %>

    <div class="cart-item">
        <div class="item-info">
            <h3><%= item.getName() %></h3>
            <p>₹ <%= item.getPrice() %></p>
        </div>

        <div class="qty-box">
            <form action="cartServlet" method="get">
                <input type="hidden" name="action" value="dec">
                <input type="hidden" name="itemId" value="<%= item.getMenuId() %>">
                <button class="qty-btn" <%= item.getQuantity() == 1 ? "disabled" : "" %>>−</button>
            </form>

            <span class="qty"><%= item.getQuantity() %></span>

            <form action="cartServlet" method="get">
                <input type="hidden" name="action" value="inc">
                <input type="hidden" name="itemId" value="<%= item.getMenuId() %>">
                <button class="qty-btn">+</button>
            </form>
        </div>

        <form action="cartServlet">
            <input type="hidden" name="action" value="remove">
            <input type="hidden" name="itemId" value="<%= item.getMenuId() %>">
            <button class="remove-btn">🗑️</button>
        </form>

        <div class="price">₹ <%= item.getSubtotal() %></div>
    </div>

    <% } %>

    <div class="total-box">Total: ₹ <%= total %></div>

    <div class="place-order">
        <% if (username == null) { %>
            <form action="login.jsp">
                <button class="primary-btn">Login to Place Order 🔐</button>
            </form>
        <% } else { %>
            <form action="PlaceOrderServlet" method="post">
                <button class="primary-btn">Place Order 🚀</button>
            </form>
        <% } %>
    </div>
</div>

<% } %>

</body>
</html>
