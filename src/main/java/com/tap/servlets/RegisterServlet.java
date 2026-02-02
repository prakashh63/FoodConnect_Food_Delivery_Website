package com.tap.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.tap.conn.DBConnection;
import com.tap.model.*;


@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone_number = req.getParameter("number");
		String password = req.getParameter("password");
		
		
		String insertQuery = "Insert into register(`fullname`, `email`, `phone_number`, `password`)"
				+ "values(?,?,?,?)";

		
		try( Connection con = DBConnection.getConnection(); PreparedStatement pstmt = con.prepareStatement(insertQuery);  ){
			
			pstmt.setString(1, name);
			pstmt.setString(2, email);
			pstmt.setString(3, phone_number);
			pstmt.setString(4, password);
			pstmt.executeUpdate();
			
			HttpSession session = req.getSession();
			resp.sendRedirect("login.jsp");
		
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
