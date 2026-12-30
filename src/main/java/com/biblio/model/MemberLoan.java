package com.biblio.model;

import java.sql.Date;

public class MemberLoan {

	private int memberId,bookId,loanId,reservationId;
	private String last_name,first_name,phone,address,email,title,author;
	private Date loan_date,return_date;
	
	private int duration;
	private int daysLeft;
	private int quantity;
	
	public MemberLoan(int memberId, int bookId, int loanId, String last_name, String first_name, String phone,
			String address, String email, String title, String author, int quantity,Date loan_date, Date return_date) {
		super();
		this.memberId = memberId;
		this.bookId = bookId;
		this.loanId = loanId;
		this.last_name = last_name;
		this.first_name = first_name;
		this.phone = phone;
		this.address = address;
		this.email = email;
		this.title = title;
		this.author = author;
		this.quantity = quantity;
		this.loan_date = loan_date;
		this.return_date = return_date; 
	}

	public MemberLoan(int memberId, int bookId, int reservationId, String last_name, String first_name,
			String phone, String address, String email, String title, String author, int quantity) {
		super();
		this.memberId = memberId;
		this.bookId = bookId;
		this.reservationId = reservationId;
		this.last_name = last_name;
		this.first_name = first_name;
		this.phone = phone;
		this.address = address;
		this.email = email;
		this.title = title;
		this.author = author;
		this.quantity = quantity;
	}

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public int getLoanId() {
		return loanId;
	}
	
	

	public int getReservationId() {
		return reservationId;
	}

	public void setReservationId(int reservationId) {
		this.reservationId = reservationId;
	}

	public void setLoanId(int loanId) {
		this.loanId = loanId;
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

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}
	
	

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public Date getLoan_date() {
		return loan_date;
	}

	public void setLoan_date(Date loan_date) {
		this.loan_date = loan_date;
	}

	public Date getReturn_date() {
		return return_date;
	}

	public void setReturn_date(Date return_date) {
		this.return_date = return_date;
	}

	public int getDuration() {
		int duration = (int) (((this.getReturn_date().getTime() - this.getLoan_date().getTime())/ (1000 * 60 * 60 * 24)) % 365);
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public int getDaysLeft() {
		java.util.Date date = new java.util.Date();
		java.sql.Date sqlDate = new Date(date.getTime());
		
		int daysLeft = (int) ((( this.getReturn_date().getTime() - sqlDate.getTime() )/ (1000 * 60 * 60 * 24)) % 365);
		
		return daysLeft+1;
	}

	public void setDaysLeft(int daysLeft) {
		this.daysLeft = daysLeft;
	}
	
	
	
	
	
	
	
	
}

 
