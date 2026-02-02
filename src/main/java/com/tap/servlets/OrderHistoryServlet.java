package com.tap.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpl.OrderDaoImpl;
import com.tap.model.Order;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/OrderHistoryServlet")
public class OrderHistoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int userId = (int) session.getAttribute("userId");

        OrderDaoImpl dao = new OrderDaoImpl();
        List<Order> orders = dao.getOrdersByUser(userId);

        req.setAttribute("orders", orders);
        req.getRequestDispatcher("orderhistory.jsp").forward(req, resp);
    }
}
