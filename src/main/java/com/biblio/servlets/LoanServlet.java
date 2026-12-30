package com.biblio.servlets;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
 

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.biblio.dao.MemberDao;
import com.biblio.dao.BookDao;
import com.biblio.dao.LoanDao;
import com.biblio.model.Book;
import com.biblio.model.Loan; 

/**
 * Servlet implementation class LoanServlet
 */
@WebServlet("/loan")
public class LoanServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private BookDao bookDao;
	private MemberDao memberDao;
	private LoanDao loanDao;
	public void init() {
		bookDao = new BookDao();
		memberDao = new MemberDao();
		loanDao = new LoanDao();
	}
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoanServlet() {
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
			RequestDispatcher dispatcher = request.getRequestDispatcher("loan.jsp");
			dispatcher.forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("bookId"));
		String last_name = request.getParameter("last_name"); 
		String first_name = request.getParameter("first_name");
		String phone = request.getParameter("phone"); 
		int quantity= Integer.parseInt(request.getParameter("quantity"));
		
		if(!last_name.trim().equals("") || !first_name.trim().equals("") || !phone.trim().equals("")) {
			int member_id = memberDao.selectMemberId(last_name, first_name, phone);
			if(member_id > 0) {
				Date loan_date = Date.valueOf(request.getParameter("loan_date"));
				Date return_date = Date.valueOf(request.getParameter("return_date"));
				
				
				int loanDays = (int) (((return_date.getTime() - loan_date.getTime())/ (1000 * 60 * 60 * 24)) % 365);
				if(loanDays>=2 && loanDays <=15) {
					try {
						LoanDao.insertLoan( new Loan(id,member_id,loan_date,return_date));
						bookDao.updateQuantity(quantity-1,id);
						
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					request.setAttribute("message", "Loan recorded");
					request.setAttribute("type","success");
				}else {
					request.setAttribute("message", "Loans must last between 2 and 15 days");
					request.setAttribute("type","warning");
				}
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
		
//		System.out.println(id);
//		System.out.println(last_name);
//		System.out.println(first_name);
//		System.out.println(phone);

}
	
}
