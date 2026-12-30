package com.biblio.model;

import java.sql.Date;

public class Member {
	
	protected int id;
	protected String last_name,first_name,national_id,gender, address,	phone,	email,	profession,	status,birth_date;
	
	
	 
	public Member() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Member(int id, String last_name, String first_name, String national_id, String gender,String birth_date, String address, String phone,
			String email, String profession, String status) {
		super();
		this.id = id;
		this.last_name = last_name;
		this.first_name = first_name;
		this.national_id = national_id;
		this.gender = gender;
		this.birth_date = birth_date;
		this.address = address;
		this.phone = phone;
		this.email = email;
		this.profession = profession;
		this.status = status;
		
	}
//	last_name	first_name	national_id	gender	birth_date	address	phone	email	profession	status	

	public Member( String last_name, String first_name, String national_id, String gender,String birth_date, String address, String phone,
			String email, String profession, String status) {
		super(); 
		this.last_name = last_name;
		this.first_name = first_name;
		this.national_id = national_id;
		this.gender = gender;
		this.birth_date = birth_date;
		this.address = address;
		this.phone = phone;
		this.email = email;
		this.profession = profession;
		this.status = status;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getLast_name() {
		return last_name;
	}
	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}
	public String getFirst_name() {
		return first_name;
	}
	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}
	public String getNational_id() {
		return national_id;
	}
	public void setNational_id(String national_id) {
		this.national_id = national_id;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getProfession() {
		return profession;
	}
	public void setProfession(String profession) {
		this.profession = profession;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getBirth_date() {
		return birth_date;
	}
	public void setBirth_date(String birth_date) {
		this.birth_date = birth_date;
	}	
	
	
	

}
