package com.biblio.servlets;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.biblio.dao.MemberDao;
import com.biblio.dao.BookDao;
import com.biblio.dao.LoanDao;
import com.biblio.dao.ReservationDao;
import com.biblio.model.Book;
import com.biblio.model.Loan;
import com.biblio.model.Reservation;

/**
 * Servlet implementation class ReservationServlet
 */
@WebServlet("/reserve")
public class ReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private BookDao bookDao;
	private MemberDao memberDao;
	private LoanDao loanDao;
	private ReservationDao resDao;
	public void init() {
		bookDao = new BookDao();
		memberDao = new MemberDao();
		loanDao = new LoanDao();
		resDao = new ReservationDao();
	}
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ReservationServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		if(request.getParameter("id") == null) {
			response.sendRedirect("/biblio/lendbook");
		}else {
			int id = Integer.parseInt(request.getParameter("id"));
			Book bookData = (Book) bookDao.selectBook(id);
			request.setAttribute("bookData", bookData);
			RequestDispatcher dispatcher = request.getRequestDispatcher("reservation.jsp");
			dispatcher.forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id = Integer.parseInt(request.getParameter("bookId"));
		String last_name = request.getParameter("last_name"); 
		String first_name = request.getParameter("first_name");
		String phone = request.getParameter("phone");  
		
		if(!last_name.trim().equals("") || !first_name.trim().equals("") || !phone.trim().equals("")) {
			int member_id = memberDao.selectMemberId(last_name, first_name, phone);
			if(member_id > 0) {
				
				try {
					resDao.newReservation(new Reservation(id,member_id));
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				request.setAttribute("message", "Reservation recorded!");
				request.setAttribute("type","success");
				
			 
			}else {
				request.setAttribute("message", "This member does not exist!");
				request.setAttribute("type","warning");
			}
			
//					
					
				 
		}else {
			request.setAttribute("message", "Empty field(s)");
			request.setAttribute("type","danger");
			
		}
		
		doGet(request, response);
	}

}
