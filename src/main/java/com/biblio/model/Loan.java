package com.biblio.model;
import java.sql.Date;
public class Loan {
	
	private int id;
	private int book_id;
	private int member_id;
	private Date loan_date;
	private Date return_date;
	
	
	public Loan(int id, int book_id, int member_id, Date loan_date, Date return_date) {
		super();
		this.id = id;
		this.book_id = book_id;
		this.member_id = member_id;
		this.loan_date = loan_date;
		this.return_date = return_date;
	}
	
	public Loan(  int book_id, int member_id, Date loan_date, Date return_date) {
		super(); 
		this.book_id = book_id;
		this.member_id = member_id;
		this.loan_date = loan_date;
		this.return_date = return_date;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getBook_id() {
		return book_id;
	}

	public void setBook_id(int book_id) {
		this.book_id = book_id;
	}

	public int getMember_id() {
		return member_id;
	}

	public void setMember_id(int member_id) {
		this.member_id = member_id;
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
	
	
	
	

}
