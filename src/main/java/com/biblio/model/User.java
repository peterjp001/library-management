package com.biblio.model;

public class User {


	protected int id;
	protected int member_id;
	protected String username;
	protected String password;
	protected String role;
	


	
	public User() {
	}
	
	public User(int id, int member_id, String username,String role) {
		super();
		this.id = id; 
		this.username = username; 
		this.role = role;
	}
	

	public User(int id, String username, String password,String role) {
		super();
		this.id = id;
		this.username = username;
		this.password = password; 
		this.role = role;
	}
	public User(String username, String password,String role) {
		super(); 
		this.username = username;
		this.password = password; 
		this.role = role;
	}
	
	public User(int id, String username,String role) {
		super();
		this.id = id; 
		this.username = username; 
		this.role = role;
	}
	public User(int id, String password) {
		super();
		this.id = id; 
		this.password = password;  
	}
	

	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public int getMember_id() {
		return member_id;
	}


	public void setMember_id(int member_id) {
		this.member_id = member_id;
	}

	public String getUsername() {
		return username;
	}


	public void setUsername(String username) {
		this.username = username;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

}
