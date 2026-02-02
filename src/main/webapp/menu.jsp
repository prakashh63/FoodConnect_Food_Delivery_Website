<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.Menu" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Menu | Food Connect</title>
<link rel="stylesheet" href="css/menu.css">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">

</head>

<body>

<%
    String username = (String) session.getAttribute("username");
%>

<!-- ===== NAVBAR (SAME AS RESTAURANTS) ===== -->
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
    <h2>Menu</h2>
    <p>Choose from delicious items</p>
</div>

<!-- ===== MENU GRID ===== -->
<div class="menu-container">

<%
    List<Menu> list = (List<Menu>) request.getAttribute("menulist");

    if (list != null && !list.isEmpty()) {
        for (Menu li : list) {
%>
    <div class="menu-card">

        <img src="<%= li.getImage() %>" alt="<%= li.getName() %>">

        <div class="menu-info">
            <h3><%= li.getName() %></h3>

            <div class="menu-price">₹ <%= li.getPrice() %></div>

            <div class="rating">⭐ <%= li.getRating() %></div>

            <form action="cartServlet" method="get">
                <input type="hidden" name="action" value="add">
                <input type="hidden" name="menuId" value="<%= li.getId() %>">
                <input type="hidden" name="name" value="<%= li.getName() %>">
                <input type="hidden" name="price" value="<%= li.getPrice() %>">

                <button type="submit" class="add-btn">Add to Cart</button>
            </form>
        </div>

    </div>
<%
        }
    } else {
%>
    <div class="empty">No menu items found 😔</div>
<%
    }
%>

</div>

</body>
</html>
