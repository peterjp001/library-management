package com.biblio.servlets;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.biblio.dao.MemberDao;
import com.biblio.dao.UserDao;
import com.biblio.model.Member;
import com.biblio.model.User; 

 
@WebServlet("/editMember")
public class EditMemberServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private MemberDao memberDao;
	private UserDao UserDao;
	
	public void init() {
		 memberDao = new MemberDao();
		 UserDao = new UserDao();
	}
    
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		if(request.getParameter("id") == null) {
			response.sendRedirect("/biblio/member");
		}
		else {
			int id = Integer.parseInt(request.getParameter("id"));
			Member memberData =  memberDao.selectMember(id); 
			if(memberData == null) {
				response.sendRedirect("/biblio/member");
			}else { 
					request.setAttribute("memberData", memberData);  
					RequestDispatcher dispatcher = request.getRequestDispatcher("edit_member.jsp");
					dispatcher.forward(request, response);
			}
			
		}
	}

	 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id = Integer.parseInt(request.getParameter("id"));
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
		try {
			memberDao.updateMember(new Member(id,last_name, first_name, national_id, gender,birth_date, address, phone, email, profession, status));
			request.setAttribute("message", "Member updated");
			request.setAttribute("type","success");
			doGet(request, response);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}

}
