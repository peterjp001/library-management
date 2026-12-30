package com.biblio.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.biblio.model.Loan;
import com.biblio.model.MemberLoan;
import com.biblio.model.User;
 

public class LoanDao {
	
	private static final String MAKE_LOAN = "INSERT INTO loans (book_id, member_id, loan_date, return_date) VALUES(?,?,?,?)";
	private static final String LIST_ALL_LOANS_WITH_MEMBER = "select members.id as memberId,books.id as bookId, loans.id as loanId , last_name,first_name,phone,address,email,title,author,quantity,loan_date,return_date,loan_status from members inner join loans on members.id = loans.member_id inner join books where loans.book_id = books.id AND loans.loan_status = 1"; 
	private static final String UPDATE_LOAN_STATUS = "UPDATE loans set loan_status = 0 WHERE id = ?";
	
	
	
	
	public static void insertLoan(Loan loan) throws SQLException {
		 
		// try-with-resource statement will auto close the connection.
		try( Connection connection =   dbConnection.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(MAKE_LOAN)) {
			preparedStatement.setInt(1, loan.getBook_id());
			preparedStatement.setInt(2, loan.getMember_id()); 
			preparedStatement.setDate(3, (Date) loan.getLoan_date());
			preparedStatement.setDate(4, (Date) loan.getReturn_date());  
			System.out.println(preparedStatement);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public List<MemberLoan> selectAllLoans() {

 
		// using try-with-resources to avoid closing resources (boiler plate code)
		List<MemberLoan> memberLoans = new ArrayList<>();
		// Step 1: Establishing a Connection
		try (Connection connection =   dbConnection.getConnection();

				// Step 2:Create a statement using connection object
			PreparedStatement preparedStatement = connection.prepareStatement(LIST_ALL_LOANS_WITH_MEMBER);) {
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				int memberId = rs.getInt("memberId");
				int bookId = rs.getInt("bookId");
				int loanId = rs.getInt("loanId");
				String last_name = rs.getString("last_name");
				String first_name = rs.getString("first_name"); 
				String phone = rs.getString("phone");
				String email = rs.getString("email");
				String address = rs.getString("address"); 
				String title = rs.getString("title");
				String author = rs.getString("author"); 
				int quantity = rs.getInt("quantity");
				Date loan_date = Date.valueOf(rs.getString("loan_date"));
				Date return_date = Date.valueOf(rs.getString("return_date")); 
				 
				memberLoans.add(new MemberLoan(memberId,bookId,loanId,last_name,first_name,phone,address,email,title,author,quantity,loan_date,return_date));
			 
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		return memberLoans;
	}
	
	
	public boolean updateLoanStatus(int loanId) throws SQLException {
		boolean rowUpdated;
		try (Connection connection =   dbConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(UPDATE_LOAN_STATUS)) {
			statement.setInt(1, loanId);  
			rowUpdated = statement.executeUpdate() > 0;
		}
		return rowUpdated;
	}

}
