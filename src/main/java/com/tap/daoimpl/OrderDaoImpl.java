package com.tap.daoimpl;



import java.sql.*;
import java.util.*;

import com.tap.conn.DBConnection;
import com.tap.dao.OrderDao;
import com.tap.model.Order;
import com.tap.model.OrderItem;

public class OrderDaoImpl implements OrderDao {

    // 🔹 Get all orders of a user
 
    // 🔹 Get items of an order
    public List<OrderItem> getOrderItems(int orderId) {

        List<OrderItem> items = new ArrayList<>();

        String itemSql = "SELECT * FROM order_items WHERE order_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(itemSql)) {

            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                OrderItem item = new OrderItem();
                item.setItemId(rs.getInt("item_id"));
                item.setOrderId(orderId);
                item.setMenuId(rs.getInt("menu_id"));
                item.setItemName(rs.getString("item_name"));
                item.setPrice(rs.getDouble("price"));
                item.setQuantity(rs.getInt("quantity"));

                items.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }

	public List<Order> getOrdersByUser(int userId) {
		 List<Order> orders = new ArrayList<>();

	        String orderSql = "SELECT * FROM orders WHERE user_id=? ORDER BY order_date DESC";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(orderSql)) {

	            ps.setInt(1, userId);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                Order order = new Order();
	                order.setOrderId(rs.getInt("order_id"));
	                order.setUserId(rs.getInt("user_id"));
	                order.setTotalAmount(rs.getDouble("total_amount"));
	                order.setOrderDate(rs.getTimestamp("order_date"));

	                // 🔹 fetch items for this order
	                order.setItems(getOrderItems(order.getOrderId()));

	                orders.add(order);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return orders;
	}

	
}
