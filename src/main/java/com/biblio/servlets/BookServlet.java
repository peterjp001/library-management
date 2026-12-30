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

import com.biblio.dao.BookDao;
//import com.biblio.dao.UserDao;
import com.biblio.model.Book;
//import com.biblio.model.User;
import com.biblio.model.User;

/**
 * Servlet implementation class BookServlet
 */
@WebServlet("/book")
public class BookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
private BookDao bookDao;
	
	public void init() {
		bookDao = new BookDao();
	}
    /**
     * @see HttpServlet#HttpServlet()
     */
    

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		List<Book> listBook = bookDao.selectAllBooks();
		int categoryCount = bookDao.countCategories();
		int authorCount = bookDao.countAuthors();
		request.setAttribute("listBook", listBook);
		request.setAttribute("categoryCount",categoryCount);
		request.setAttribute("authorCount",authorCount);
		RequestDispatcher biblio = request.getRequestDispatcher("/book.jsp");
		biblio.forward(request, response); 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	       String title = request.getParameter("title");
           String author = request.getParameter("author"); 
           String publication_date = request.getParameter("publication_date"); 
           String summary = request.getParameter("summary"); 
           String category = request.getParameter("category"); 
           String quantity = request.getParameter("quantity"); 
           String book_condition = request.getParameter("book_condition"); 
		
		if(!title.trim().equals("") && !author.trim().equals("") && !publication_date.trim().equals("") && !summary.trim().equals("") && !category.trim().equals("") && !quantity.trim().equals("") && !book_condition.trim().equals("")) { 
				
				try {
					bookDao.insertBook(new Book(title, author, publication_date, summary, category, quantity, book_condition));
					request.setAttribute("message", "Book added!");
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