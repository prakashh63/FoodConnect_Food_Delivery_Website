package com.tap.dao;

import java.util.List;

import com.tap.model.*;

public interface MenuDao {
	public List<Menu> getMenuByRestaurantId(int id);

}
