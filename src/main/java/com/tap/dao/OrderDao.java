package com.tap.dao;

import java.util.List;

import com.tap.model.Order;
import com.tap.model.OrderItem;


public interface OrderDao {

    List<Order> getOrdersByUser(int userId);

    List<OrderItem> getOrderItems(int orderId);
}

