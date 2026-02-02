package com.tap.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpl.MenuDaoImpl;
import com.tap.model.Menu;


import jakarta.servlet.http.HttpSession;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/MenuServlet")
public class MenuServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int restaurantId = Integer.parseInt( req.getParameter("restaurantId") );
		
		 HttpSession session = req.getSession();
	     session.setAttribute("restaurantId", restaurantId);

		
		
		
		
		MenuDaoImpl menu = new MenuDaoImpl();
		List<Menu> menuList =  menu.getMenuByRestaurantId(restaurantId);
		req.setAttribute( "menulist",menuList);
		req.getRequestDispatcher("menu.jsp").forward(req, resp);
	}
	
	
}
