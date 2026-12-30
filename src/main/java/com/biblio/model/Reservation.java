package com.biblio.model;

public class Reservation {
	
	private int id;
	private int bookId;
	private int memberId;
	private boolean status;
	
	
	public Reservation(  int bookId, int memberId) {
		super(); 
		this.bookId = bookId;
		this.memberId = memberId; 
	}
	
	
	public Reservation(int id, int bookId, int memberId, boolean status) {
		super();
		this.id = id;
		this.bookId = bookId;
		this.memberId = memberId;
		this.status = status;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public int getBookId() {
		return bookId;
	}


	public void setBookId(int bookId) {
		this.bookId = bookId;
	}


	public int getMemberId() {
		return memberId;
	}


	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}


	public boolean isStatus() {
		return status;
	}


	public void setStatus(boolean status) {
		this.status = status;
	}
	
	
	
	
	

}
