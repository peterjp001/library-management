package com.biblio.servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.biblio.dao.BookDao;
import com.biblio.model.Book;

/**
 * Servlet implementation class LendBookServlet
 */
@WebServlet("/lendbook")
public class LendBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	private BookDao bookDao;
    /**
     * @see HttpServlet#HttpServlet()
     */
	
	public void init() {
		bookDao = new BookDao();
	}
	
    public LendBookServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		List<Book> listBook = bookDao.selectAllBooks();
		request.setAttribute("listBook", listBook); 
		RequestDispatcher biblio = request.getRequestDispatcher("/lend_book.jsp");
		biblio.forward(request, response); 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
