package com.tap.servlets;

import java.io.IOException;

import com.tap.model.Cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/cartServlet")
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        String action = req.getParameter("action");

        if ("add".equals(action)) {
            addItem(req, cart);
        }
        else if ("update".equals(action)) {
            updateItem(req, cart);
        }
        else if ("inc".equals(action)) {
            int menuId = Integer.parseInt(req.getParameter("itemId"));
            cart.incrementingQuantity(menuId);
        }
        else if ("dec".equals(action)) {
            int menuId = Integer.parseInt(req.getParameter("itemId"));
            cart.decrementingQuantity(menuId);
        }else if ("remove".equals(action)) {
        	int menuId = Integer.parseInt(req.getParameter("itemId"));
            cart.removeItem(menuId);
        }


        resp.sendRedirect("cartitem.jsp");
    }

    private void updateItem(HttpServletRequest req, Cart cart) {
        int menuId = Integer.parseInt(req.getParameter("itemId"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));
        cart.updateItemInCart(menuId, quantity);
    }

    private void addItem(HttpServletRequest req, Cart cart) {
        int menuId = Integer.parseInt(req.getParameter("menuId"));
        String name = req.getParameter("name");
        double price = Double.parseDouble(req.getParameter("price"));
        cart.addItemInCart(menuId, name, price);
    }
}
