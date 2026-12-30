package com.biblio.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.biblio.model.Member;
import com.biblio.model.User; 
 	
public class MemberDao {
//	com.mysql.cj.jdbc.ClientPreparedStatement: INSERT INTO members   (last_name,	first_name,	national_id, gender, birth_date, address,	phone,	email,	profession,	status) VALUES  ('Jean Pierre','Wendy','3009-0092344','male','Etudiant','2022-05-10','Caracolie','48423991','wendy@gmail.com','Agronome');
	private static final String INSERT_MEMBER_SQL = "INSERT INTO members   (last_name,first_name,national_id,gender,birth_date,address,phone,email,profession,status) VALUES  (?,?,?,?,?,?,?,?,?,?);";
	private static final String SELECT_MEMBER_BY_ID = "select * from members where id = ?";
	private static final String SELECT_ALL_MEMBERS = "select * from members";
//	private static final String DELETE_MEMBER_SQL = "delete from members where id = ?;";
	private static final String UPDATE_MEMBER_SQL = "update members set last_name = ?, first_name = ?, national_id = ?, gender = ?,	birth_date=?,	address= ?,	phone = ?,	email = ?,	profession = ?,	status = ?	 where id = ?;"; 
	private static final String FIND_MEMBER_ID_BY_FLP = "select id from members where last_name = ? and first_name = ? and phone = ?";


	public static void insertMember(Member member) throws SQLException {
		 
		// try-with-resource statement will auto close the connection.
		try( Connection connection =   dbConnection.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(INSERT_MEMBER_SQL)) {
			preparedStatement.setString(1, member.getLast_name());
			preparedStatement.setString(2, member.getFirst_name()); 
			preparedStatement.setString(3, member.getNational_id());
			preparedStatement.setString(4, member.getGender()); 
			preparedStatement.setString(5, member.getBirth_date());
			preparedStatement.setString(6, member.getAddress()); 
			preparedStatement.setString(7, member.getPhone());
			preparedStatement.setString(8, member.getEmail());
			preparedStatement.setString(9, member.getProfession());
			preparedStatement.setString(10, member.getStatus()); 
			System.out.println(preparedStatement);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static List<Member> selectAllMembers() {

		// using try-with-resources to avoid closing resources (boiler plate code)
		List<Member> members = new ArrayList<>();
		// Step 1: Establishing a Connection
		try (Connection connection =   dbConnection.getConnection();

				// Step 2:Create a statement using connection object
			PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_MEMBERS);) {
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				int id = rs.getInt("id");
				String last_name = rs.getString("last_name");
				String first_name = rs.getString("first_name");
				String national_id = rs.getString("national_id");
				String gender = rs.getString("gender");
				String address = rs.getString("address"); 
				String phone = rs.getString("phone");
				String email = rs.getString("email"); 
				String profession = rs.getString("profession");
				String status = rs.getString("status");
				String birth_date = rs.getString("birth_date"); 
				members.add(new Member(id, last_name, first_name, national_id, gender,birth_date, address, phone, email, profession, status));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return members;
	}
	
	public Member selectMember(int id) {
		Member member = null;
			// Step 1: Establishing a Connection
		try (Connection connection  =   dbConnection.getConnection();
				
			// Step 2:Create a statement using connection object
			PreparedStatement preparedStatement = connection.prepareStatement(SELECT_MEMBER_BY_ID);) {
			preparedStatement.setInt(1, id);
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				int member_id = rs.getInt("id");
				String last_name = rs.getString("last_name");
				String first_name = rs.getString("first_name");
				String national_id = rs.getString("national_id");
				String gender = rs.getString("gender");
				String address = rs.getString("address"); 
				String phone = rs.getString("phone");
				String email = rs.getString("email"); 
				String profession = rs.getString("profession");
				String status = rs.getString("status");
				String birth_date = rs.getString("birth_date");
				member = new Member(member_id, last_name, first_name, national_id, gender,birth_date, address, phone, email, profession, status);
			}
		} catch (SQLException e) {
			e.printStackTrace();		}
		return member;
	}
	
	public int selectMemberId(String last_name, String first_name, String phone) {
		int  member_id = 0;
			// Step 1: Establishing a Connection
		try (Connection connection  =   dbConnection.getConnection();
				
			// Step 2:Create a statement using connection object
			PreparedStatement preparedStatement = connection.prepareStatement(FIND_MEMBER_ID_BY_FLP);) {
			preparedStatement.setString(1, last_name);
			preparedStatement.setString(2, first_name);
			preparedStatement.setString(3, phone);
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) { 
				 member_id = rs.getInt("id");
				}
		} catch (SQLException e) {
			e.printStackTrace();		}
		return member_id;
	}
	
	public boolean updateMember(Member member) throws SQLException {
		boolean rowUpdated;
		try (Connection connection =   dbConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(UPDATE_MEMBER_SQL);) {
			statement.setString(1, member.getLast_name());
			statement.setString(2, member.getFirst_name()); 
			statement.setString(3, member.getNational_id());
			statement.setString(4, member.getGender()); 
			statement.setString(5, member.getBirth_date());
			statement.setString(6, member.getAddress()); 
			statement.setString(7, member.getPhone());
			statement.setString(8, member.getEmail());
			statement.setString(9, member.getProfession());
			statement.setString(10, member.getStatus());
			statement.setInt(11, member.getId());

			rowUpdated = statement.executeUpdate() > 0;
		}
		return rowUpdated;
	}
	
	public int countMembers() {
		int memberCount = 0;
		// Step 1: Establishing a Connection
		try (Connection connection =   dbConnection.getConnection();
				// Step 2:Create a statement using connection object
				PreparedStatement preparedStatement = connection.prepareStatement("select count(id) as memberCount from members")) {
			 
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				memberCount = rs.getInt("memberCount"); 
			}
		} catch (SQLException e) {
			e.printStackTrace();		}
		return memberCount;
	}
}
