package com.tap.model;

import java.util.HashMap;
import java.util.Map;

public class Cart {

	Map<Integer, CartItem> items = new HashMap<>();
	
	public Map<Integer,CartItem> getItems(){
		return items;
	}
	
	
	
	
	
	public void addItemInCart(int menuId, String name, double price) {
		
		if(items.containsKey(menuId)) {
			
			CartItem cart = items.get(menuId);
			cart.setQuantity( cart.getQuantity() + 1);
			
		}else {
			items.put(menuId, new CartItem(menuId, name, price, 1) );
		}
		
	}


//	REMOVE ITEM
	public void removeItem(int menuId) {
		items.remove(menuId);
	}


//		UPDATE THE ITEM
	public void updateItemInCart(int menuId, int quantity) {
		if(items.containsKey(menuId)) {
			if(quantity<=0) {
				items.remove(menuId);
			}else {
				items.get(menuId).setQuantity(quantity);
			}
		}
		
	}
	
	

	
	public void incrementingQuantity(int menuId) {
	    if (!items.containsKey(menuId)) return;
	    CartItem item = items.get(menuId);
	    item.setQuantity(item.getQuantity() + 1);
	}

	public void decrementingQuantity(int menuId) {
	    if (!items.containsKey(menuId)) return;
	    CartItem item = items.get(menuId);
	    int qty = item.getQuantity() - 1;

	    if (qty <= 0) {
	        items.remove(menuId);
	    } else {
	        item.setQuantity(qty);
	    }
	}

	

}
