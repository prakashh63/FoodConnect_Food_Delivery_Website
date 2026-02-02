package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.conn.DBConnection;
import com.tap.dao.MenuDao;
import com.tap.model.Menu;

public class MenuDaoImpl implements MenuDao {

	@Override
	public List<Menu> getMenuByRestaurantId(int id) {
		
		List<Menu> li = new ArrayList<>();
		
		String sql ="select id,restaurantId,name,price, image,rating from menu where restaurantId = ?";
		
		try( Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql);
				){
			pstmt.setInt(1,id);
			ResultSet rs = pstmt.executeQuery();  
				
			while(rs.next()) {
				
				Menu m = new Menu();
				
				m.setId(rs.getInt("id"));
				m.setRestaurantId(rs.getInt("restaurantId"));
				m.setImage(rs.getString("image"));
				m.setName(rs.getString("name"));
				m.setPrice(rs.getDouble("price"));
				m.setRating(rs.getDouble("rating"));
				
				li.add(m);
			}
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
		return li;
	}
 
}
