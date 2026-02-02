<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.Restaurants" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> Restaurant | Food Connect</title>

<link rel="stylesheet" href="css/theme.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">

</head>

<body>

<%
    String username = (String) session.getAttribute("username");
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

<!-- ===== HEADER ===== -->
<div class="header">
    <h2>Restaurants Near You</h2>
    <p>Order delicious food from top restaurants</p>
</div>

<!-- ===== RESTAURANT LIST ===== -->
<div class="container">

<%
    List<Restaurants> list = (List<Restaurants>) request.getAttribute("restaurants");

    if (list != null && !list.isEmpty()) {
        for (Restaurants r : list) {
%>
    <a href="MenuServlet?restaurantId=<%= r.getId() %>" class="card-link">
        <div class="card">
            <img src="<%= r.getImage() %>" alt="Restaurant Image">

            <div class="card-content">
                <h3><%= r.getName() %></h3>

<div class="status active">
    <%= r.getStatus() %>
</div>

                <div class="location">
                    <span>📍</span>
                    <span><%= r.getLocation() %></span>
                </div>

                <p class="desc"><%= r.getDescription() %></p>

                <div class="rating">⭐ <%= r.getRating() %></div>

                <div class="view-menu-btn">View Menu</div>
            </div>
        </div>
    </a>
<%
        }
    } else {
%>
    <div class="empty">No restaurants available 😔</div>
<%
    }
%>

</div>

</body>
</html>
