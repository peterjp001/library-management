package com.biblio.model;

public class Book {
	
	private int id,bookCount,loanedBookCount;
	private String title, author,publication_date,summary,category,quantity,book_condition;	
	

	public Book() {
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	public Book(String author,int bookCount, int loanedBookCount ) {
		super();
		this.bookCount = bookCount;
		this.loanedBookCount = loanedBookCount;
		this.author = author;
	}
	
	public Book(String category,int bookCount ) {
		super();
		this.bookCount = bookCount; 
		this.category = category;
	}




	public Book(int id, String title, String author, String publication_date, String summary, String category,
			String quantity, String book_condition) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.publication_date = publication_date;
		this.summary = summary;
		this.category = category;
		this.quantity = quantity;
		this.book_condition = book_condition;
	}
	
	public Book( String title, String author, String publication_date, String summary, String category,
			String quantity, String book_condition) {
		super(); 
		this.title = title;
		this.author = author;
		this.publication_date = publication_date;
		this.summary = summary;
		this.category = category;
		this.quantity = quantity;
		this.book_condition = book_condition;
	}



	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getPublication_date() {
		return publication_date;
	}

	public void setPublication_date(String publication_date) {
		this.publication_date = publication_date;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getBook_condition() {
		return book_condition;
	}

	public void setBook_condition(String book_condition) {
		this.book_condition = book_condition;
	}



	public int getBookCount() {
		return bookCount;
	}



	public int getLoanedBookCount() {
		return loanedBookCount;
	}



	public void setLoanedBookCount(int loanedBookCount) {
		this.loanedBookCount = loanedBookCount;
	}



	public void setBookCount(int bookCount) {
		this.bookCount = bookCount;
	}
	
	

	
	

}
