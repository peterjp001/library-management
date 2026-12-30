package com.biblio.servlets;


import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.biblio.dao.BookDao;
import com.biblio.dao.MemberDao;
import com.biblio.dao.UserDao;
import com.biblio.model.Book; 

/**
 * Servlet implementation class biblioServlet
 */


@WebServlet("/home")
public class biblioServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private BookDao bookDao;
    private MemberDao memberDao;
    private UserDao userDao;

    public void init() {
		bookDao = new BookDao();
		memberDao = new MemberDao();
		userDao = new UserDao();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {	// TODO Auto-generated method stub
		
		doGet(request, response);
	}
	
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	 
		    
		    int userCount = userDao.countUsers();
			int categoryCount = bookDao.countCategories();
			int authorCount = bookDao.countAuthors();
			int bookCount = bookDao.countBooks();
			int memberCount = memberDao.countMembers();
			
			List<Book> listBook = bookDao.selectAllBooks();
			List<Book> li = bookDao.selectCustomALP();
			List<Book> lbc = bookDao.booksByCategory();
			
			request.setAttribute("lbc", lbc);
			request.setAttribute("li", li);
			request.setAttribute("listBook", listBook);
			request.setAttribute("userCount",userCount);
			request.setAttribute("memberCount",memberCount);
			request.setAttribute("categoryCount",categoryCount);
			request.setAttribute("authorCount",authorCount);
			request.setAttribute("bookCount", bookCount);
			RequestDispatcher biblio = request.getRequestDispatcher("/home.jsp");
			biblio.forward(request, response); 
		 
		
	}

 
}
