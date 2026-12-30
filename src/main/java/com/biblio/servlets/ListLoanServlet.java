package com.biblio.servlets;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.biblio.dao.BookDao;
import com.biblio.dao.LoanDao;
import com.biblio.model.Book;
import com.biblio.model.MemberLoan;

/**
 * Servlet implementation class ListLoanServlet
 */
@WebServlet("/listloan")
public class ListLoanServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	private LoanDao loanDao;
	private BookDao bookDao;
	
   /**
    * @see HttpServlet#HttpServlet()
    */
	
	public void init() {
		loanDao = new LoanDao();
		bookDao = new BookDao();
	}
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ListLoanServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
 
		
		List<MemberLoan> listLoan = loanDao.selectAllLoans();
		request.setAttribute("listLoan", listLoan); 
		RequestDispatcher biblio = request.getRequestDispatcher("/list_loan.jsp");
		biblio.forward(request, response); 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int loanId =Integer.parseInt(request.getParameter("loanId")); 
		int bookId =Integer.parseInt(request.getParameter("bookId")); 
		int quantity =Integer.parseInt(request.getParameter("quantity")); 
			try {
				loanDao.updateLoanStatus(loanId);
				bookDao.updateQuantity(quantity+1,bookId);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		 
			request.setAttribute("message", "Book returned");
			request.setAttribute("type","success");
		doGet(request, response);
	}

}
