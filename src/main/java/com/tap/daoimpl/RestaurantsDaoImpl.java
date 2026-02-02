package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.conn.DBConnection;
import com.tap.dao.RestaurantsDao;
import com.tap.model.Restaurants;

public class RestaurantsDaoImpl implements RestaurantsDao {

	@Override
	public List<Restaurants> getAllRestaurants() {
		
		List<Restaurants > li  = new ArrayList<>();
		String sql = "select id, name,location,rating,img,description,status from restaurants";
		try( Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()){
			
			while(rs.next()) {
				
				Restaurants rest = new Restaurants();
				
				rest.setId(rs.getInt("id"));
				rest.setName(rs.getString("name"));
				rest.setLocation(rs.getString("location"));
				rest.setRating(rs.getDouble("rating"));
				rest.setImage(rs.getString("img"));
				rest.setDescription(rs.getString("description"));
				rest.setStatus(rs.getString("status"));
				li.add(rest);
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
		return li;
	}

	
	
}
