package com.biblio.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.biblio.model.Book;
import com.biblio.model.User; 

public class BookDao {
//	count(DISTINCT(category))
	private static final String INSERT_BOOK_SQL = "INSERT INTO books  (title, author, publication_date, summary, category, quantity, book_condition) VALUES  (?,?,?,?,?,?,?)";
	private static final String SELECT_ALL_BOOKS = "select * from books";
	private static final String SELECT_BOOK_BY_ID = "select * from books where id =?";
	private static final String UPDATE_BOOK_SQL = "update books set title = ?, author = ?, publication_date = ?, summary = ?, category = ?, quantity = ? , book_condition = ? where id = ?;";
	private static final String UPDATE_QUANTITY_BOOK = "UPDATE books set quantity = ? where id = ?";
	private static final String AUTHOR_BOOK_QUANTITY = "select author, count(DISTINCT(books.id)) as bookCount, count(loans.book_id) as loanedBookCount from books inner join loans on books.id = loans.book_id GROUP by author";
	
	//	private static final String LEND_BOOK_SQL = 
	
	
	public void insertBook(Book book) throws SQLException {
		System.out.println(INSERT_BOOK_SQL);
		// try-with-resource statement will auto close the connection.
		try( Connection connection =   dbConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT_BOOK_SQL)) {
//			id	title	author	publication_date	summary	category	quantity	book_condition	
			preparedStatement.setString(1, book.getTitle());
			preparedStatement.setString(2, book.getAuthor()); 
			preparedStatement.setString(3, book.getPublication_date());
			preparedStatement.setString(4, book.getSummary());
			preparedStatement.setString(5, book.getCategory()); 
			preparedStatement.setString(6, book.getQuantity());
			preparedStatement.setString(7, book.getBook_condition());
			System.out.println(preparedStatement);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	public List<Book> selectAllBooks() {

		// using try-with-resources to avoid closing resources (boiler plate code)
		List<Book> book = new ArrayList<>();
		// Step 1: Establishing a Connection
		try (Connection connection =   dbConnection.getConnection();

				// Step 2:Create a statement using connection object
			PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_BOOKS);) {
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				int id = rs.getInt("id");
				String title = rs.getString("title");
				String author = rs.getString("author"); 
				String publication_date = rs.getString("publication_date");
				String summary = rs.getString("summary"); 
				String category = rs.getString("category");
				String quantity = rs.getString("quantity"); 
				String book_condition = rs.getString("book_condition"); 
				book.add(new Book(id,title, author, publication_date, summary, category, quantity, book_condition));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		return book;
	}
	
	public Book selectBook(int id) {
		Book book = null;
		// Step 1: Establishing a Connection
		try (Connection connection =   dbConnection.getConnection();
				// Step 2:Create a statement using connection object
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BOOK_BY_ID);) {
			preparedStatement.setInt(1, id);
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				int book_id = rs.getInt("id");
				String title = rs.getString("title");
				String author = rs.getString("author"); 
				String publication_date = rs.getString("publication_date");
				String summary = rs.getString("summary"); 
				String category = rs.getString("category");
				String quantity = rs.getString("quantity"); 
				String book_condition = rs.getString("book_condition"); 
				book = new Book(book_id,title, author, publication_date, summary, category, quantity, book_condition);
			}
		} catch (SQLException e) {
			e.printStackTrace();		}
		return book;
	}
	
	public boolean updateBook(Book book) throws SQLException {
		boolean rowUpdated;
		try (Connection connection =   dbConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(UPDATE_BOOK_SQL);) {
			statement.setString(1, book.getTitle());
			statement.setString(2, book.getAuthor()); 
			statement.setString(3, book.getPublication_date());
			statement.setString(4, book.getSummary());
			statement.setString(5, book.getCategory()); 
			statement.setString(6, book.getQuantity());
			statement.setString(7, book.getBook_condition()); 
			statement.setInt(8, book.getId());

			rowUpdated = statement.executeUpdate() > 0;
		}
		return rowUpdated;
	}
	
	public boolean updateQuantity(int quantity , int id) throws SQLException {
		boolean rowUpdated;
		try (Connection connection =   dbConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(UPDATE_QUANTITY_BOOK);) {
			statement.setInt(1, quantity);
			statement.setInt(2, id); 

			rowUpdated = statement.executeUpdate() > 0;
		}
		return rowUpdated;
	}
	
	public int countCategories() {
		int categoryCount = 0;
		// Step 1: Establishing a Connection
		try (Connection connection =   dbConnection.getConnection();
				// Step 2:Create a statement using connection object
				PreparedStatement preparedStatement = connection.prepareStatement("select count(DISTINCT(category)) as categoryCount from books")) {
			 
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				 categoryCount = rs.getInt("categoryCount"); 
			}
		} catch (SQLException e) {
			e.printStackTrace();		}
		return categoryCount;
	}
	
	public int countAuthors() {
		int authorCount = 0;
		// Step 1: Establishing a Connection
		try (Connection connection =   dbConnection.getConnection();
				// Step 2:Create a statement using connection object
				PreparedStatement preparedStatement = connection.prepareStatement("select count(DISTINCT(author)) as authorCount from books")) {
			 
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				authorCount = rs.getInt("authorCount"); 
			}
		} catch (SQLException e) {
			e.printStackTrace();		}
		return authorCount;
	}
	
	public int countBooks() {
		int bookCount = 0;
		// Step 1: Establishing a Connection
		try (Connection connection =   dbConnection.getConnection();
				// Step 2:Create a statement using connection object
				PreparedStatement preparedStatement = connection.prepareStatement("select count(id) as bookCount from books")) {
			 
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				bookCount = rs.getInt("bookCount"); 
			}
		} catch (SQLException e) {
			e.printStackTrace();		}
		return bookCount;
	} 
	
	public List<Book>  booksByCategory() {
		List<Book> lbc = new ArrayList<>();
		// Step 1: Establishing a Connection
		try (Connection connection =   dbConnection.getConnection();
				// Step 2:Create a statement using connection object
				PreparedStatement preparedStatement = connection.prepareStatement("select category, count(DISTINCT(id)) as bookCount from books GROUP by category")) {
			 
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				String category =  rs.getString("category");
				int bookCount = rs.getInt("bookCount");
				lbc.add(new Book(category,bookCount));
			}
		} catch (SQLException e) {
			e.printStackTrace();		}
		return lbc;
	} 
	
	public List<Book> selectCustomALP() {

		// using try-with-resources to avoid closing resources (boiler plate code)
		List<Book> book = new ArrayList<>();
		// Step 1: Establishing a Connection
		try (Connection connection =   dbConnection.getConnection();

				// Step 2:Create a statement using connection object
			PreparedStatement preparedStatement = connection.prepareStatement(AUTHOR_BOOK_QUANTITY);) {
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) { 
				String author = rs.getString("author");
				int bookCount = rs.getInt("bookCount"); 
				int loanedBookCount = rs.getInt("loanedBookCount"); 
				book.add(new Book(author,bookCount,loanedBookCount)); 
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		return book;
	}
}
  