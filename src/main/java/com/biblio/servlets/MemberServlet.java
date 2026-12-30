package com.biblio.servlets;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.biblio.dao.MemberDao;
import com.biblio.model.Member;
import com.biblio.model.User;

/**
 * Servlet implementation class MemberServlet
 */
@WebServlet("/member")
public class MemberServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private MemberDao memberDao;
	
	public void init() {
		MemberDao memberDao = new MemberDao();
	}
 
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		List<Member> listMember = MemberDao.selectAllMembers();
		request.setAttribute("listMember", listMember);
		RequestDispatcher biblio = request.getRequestDispatcher("/member.jsp");
		biblio.forward(request, response); 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		id	last_name	first_name	national_id	gender	birth_date	address	phone	email	profession	status	
		String last_name = request.getParameter("last_name");
		String first_name = request.getParameter("first_name"); 
		String national_id = request.getParameter("national_id"); 
		String gender = request.getParameter("gender"); 
		String birth_date = request.getParameter("birth_date");
		String address = request.getParameter("address"); 
		String email = request.getParameter("email"); 
		String phone = request.getParameter("phone");  
		String profession = request.getParameter("profession"); 
		String status = request.getParameter("status");
		
		
		if(!last_name.trim().equals("") && !first_name.trim().equals("") && !national_id.trim().equals("") && !gender.trim().equals("") 
				&& !birth_date.trim().equals("")&& !address.trim().equals("") && !email.trim().equals("")
				&& !phone.trim().equals("") && !profession.trim().equals("")&& !status.trim().equals("")) { 
				
				try {
					MemberDao.insertMember(new Member(last_name, first_name, national_id, gender,birth_date, address, phone, email, profession, status));
					request.setAttribute("message", "Member added!");
					request.setAttribute("type", "success");
					doGet(request, response);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
		}else {
			request.setAttribute("message", "Please fill in the empty fields!");
			request.setAttribute("type", "danger");
			doGet(request, response);
		}
		
	}

}
