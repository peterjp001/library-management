package com.biblio.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.biblio.model.MemberLoan;
import com.biblio.model.Reservation;
 

public class ReservationDao {
	
	private static final String INSERT_RESERVATION= "INSERT INTO reservations(book_id, member_id) VALUES (?,?)";
private static final String LIST_ALL_RESERVATION = "select members.id as memberId,books.id as bookId, reservations.id as reservationId , last_name,first_name,phone,address,email,title,author,quantity,reservations.status from members inner join reservations on members.id = reservations.member_id inner join books where reservations.book_id = books.id AND reservations.status = 1;";
	
	public void newReservation(Reservation res) throws SQLException {
		System.out.println(INSERT_RESERVATION);
		// try-with-resource statement will auto close the connection.
		try( Connection connection =   dbConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT_RESERVATION)) {
			preparedStatement.setInt(1, res.getBookId());
			preparedStatement.setInt(2, res.getMemberId());  
			System.out.println(preparedStatement);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}


	public List<MemberLoan> selectAllRes() {
 
		// using try-with-resources to avoid closing resources (boiler plate code)
		List<MemberLoan> memberLoans = new ArrayList<>();
		// Step 1: Establishing a Connection
		try (Connection connection =   dbConnection.getConnection();

				// Step 2:Create a statement using connection object
			PreparedStatement preparedStatement = connection.prepareStatement(LIST_ALL_RESERVATION);) {
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				int memberId = rs.getInt("memberId");
				int bookId = rs.getInt("bookId");
				int reservationId = rs.getInt("reservationId");
				String last_name = rs.getString("last_name");
				String first_name = rs.getString("first_name"); 
				String phone = rs.getString("phone");
				String email = rs.getString("email");
				String address = rs.getString("address"); 
				String title = rs.getString("title");
				String author = rs.getString("author"); 
				int quantity = rs.getInt("quantity"); 
				 
				memberLoans.add(new MemberLoan(memberId,bookId,reservationId,last_name,first_name,phone,address,email,title,author,quantity));
			 
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		return memberLoans;
	}
 
	
	

}
