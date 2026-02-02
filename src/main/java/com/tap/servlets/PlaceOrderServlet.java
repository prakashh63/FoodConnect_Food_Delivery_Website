package com.tap.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.tap.conn.DBConnection;
import com.tap.model.Cart;
import com.tap.model.CartItem;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);
        Cart cart = (Cart) session.getAttribute("cart");
        Integer userId = (Integer) session.getAttribute("userId");

        if (cart == null || cart.getItems().isEmpty()) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        double total = 0;
        for (CartItem item : cart.getItems().values()) {
            total += item.getSubtotal();
        }

        try (Connection con = DBConnection.getConnection()) {

            // 1️⃣ Insert order
            String orderSql = "INSERT INTO orders(user_id, total_amount) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, userId);
            ps.setDouble(2, total);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            int orderId = rs.getInt(1);

            // 2️⃣ Insert order items
            String itemSql = "INSERT INTO order_items(order_id, menu_id, item_name, price, quantity) VALUES (?,?,?,?,?)";
            PreparedStatement psItem = con.prepareStatement(itemSql);

            for (CartItem item : cart.getItems().values()) {
                psItem.setInt(1, orderId);
                psItem.setInt(2, item.getMenuId());
                psItem.setString(3, item.getName());
                psItem.setDouble(4, item.getPrice());
                psItem.setInt(5, item.getQuantity());
                psItem.executeUpdate();
            }

            session.removeAttribute("cart"); // clear cart
            resp.sendRedirect("ordersuccess.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("cartitem.jsp");
        }
    }
}
