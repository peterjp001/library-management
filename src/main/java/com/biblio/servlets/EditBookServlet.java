package com.biblio.servlets;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.biblio.dao.BookDao;
import com.biblio.model.Book;
import com.biblio.model.User;

/**
 * Servlet implementation class EditBookServlet
 */
@WebServlet("/editBook")
public class EditBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
private BookDao bookDao;
	
	public void init() {
		bookDao = new BookDao();
	}
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EditBookServlet() {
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
			response.sendRedirect("/biblio/member");
		}else {
			int id = Integer.parseInt(request.getParameter("id"));
			Book bookData = (Book) bookDao.selectBook(id);
			request.setAttribute("bookData", bookData);
			RequestDispatcher dispatcher = request.getRequestDispatcher("edit_book.jsp");
			dispatcher.forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String title = request.getParameter("title");
        String author = request.getParameter("author"); 
        String publication_date = request.getParameter("publication_date"); 
        String summary = request.getParameter("summary"); 
        String category = request.getParameter("category"); 
        String quantity = request.getParameter("quantity"); 
        String book_condition = request.getParameter("book_condition"); 
		try {
			bookDao.updateBook( new Book(id,title, author, publication_date, summary, category, quantity, book_condition));
			request.setAttribute("message", "Book updated");
			request.setAttribute("type","success");
			doGet(request, response);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
