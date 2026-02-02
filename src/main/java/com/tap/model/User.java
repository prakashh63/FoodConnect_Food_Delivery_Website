package com.tap.model;

public class User {

	
	private int id;
	private  String fullname;
	private String email;
	private String phone_number;
	private String password;
	
	public User() {}

	public User(String fullname, String email, String phone_number, String password) {
		super();
		this.fullname = fullname;
		this.email = email;
		this.phone_number = phone_number;
		this.password = password;
	}
	public void setId(int id) {
		this.id=id;
	}
	public int getId() {
		return id;
	}

	
	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone_number() {
		return phone_number;
	}

	public void setPhone_number(String phone_number) {
		this.phone_number = phone_number;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", fullname=" + fullname + ", email=" + email + ", phone_number=" + phone_number
				+ ", password=" + password + "]";
	}

	
	
	
	
	
	
	
}
