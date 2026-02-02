package com.tap.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpl.RestaurantsDaoImpl;
import com.tap.model.Restaurants;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/RestaurantsServlet")
public class RestaurantsServlet extends HttpServlet {

	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
//		HttpSession session = req.getSession();
//		String username = (String)session.getAttribute("userName");
//		
//		if(username==null || session==null) {
//			resp.sendRedirect("login.jsp");
//			return;
//		}
//		
		RestaurantsDaoImpl rest = new RestaurantsDaoImpl();
		
		req.setAttribute("restaurants",  rest.getAllRestaurants() );
		
		req.getRequestDispatcher("restaurants.jsp").forward(req, resp);;
		
	}
	
}
