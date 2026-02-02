package com.tap.servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AddToCartServlet extends HttpServlet {

	
	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int menuId = Integer.parseInt(  req.getParameter("menuId"));
		String name = req.getParameter("name");
		double price = Double.parseDouble(req.getParameter("price"));
		
		
		
		
		
		
	}
	
}
