package com.tap.model;

public class Menu {

	
	private int id;
	private int restaurantId;
	private String name;
	private double price;
	private String image;
	private double rating; 
	
	public Menu() {}

	public Menu(int id, int restaurantId, String name, double price, String image, double rating) {
		super();
		this.id = id;
		this.restaurantId = restaurantId;
		this.name = name;
		this.price = price;
		this.image = image;
		this.rating = rating;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	@Override
	public String toString() {
		return "Menu [id=" + id + ", restaurantId=" + restaurantId + ", name=" + name + ", price=" + price + ", image="
				+ image + ", rating=" + rating + "]";
	}
	
	
	
}
