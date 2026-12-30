<%@ include file="Layout/Header.jsp"  %>
<%@ include file="Layout/Navbar.jsp"  %>
	 <main class="mt-2">
    <div class="container p-2">
        <div class="row shadow ">
            <div class="col-md-12 fw-bold  fs-3 rounded  text-light bg-dark">
                Library Management  
            </div>
        </div>
        <div class="row row-cols-1 row-cols-sm-2 pt-3  row-cols-lg-4  mb-3">
          <div class="col" >
            <a href="#" class="text-decoration-none">
            <div class="card shadow">
              <div class="card-body text-dark">
                <div class="row">
                  <div class="col-sm-12"><h5>Members</h5></div>
                  <div class="col-sm-12 d-flex justify-content-between text-center">
                    <h5><c:out value="${memberCount }" /></h5><i class="bi bi-people"></i>
                  </div>
                </div>
              </div>
            </div>
            </a>
          </div>   
           <div class="col" >
            <a href="#" class="text-decoration-none">
            <div class="card shadow "  >
              <div class="card-body text-dark">
                <div class="row">
                  <div class="col-sm-12"><h5>Authors</h5></div>
                  <div class="col-sm-12 d-flex justify-content-between text-center">
                    <h5><c:out value="${authorCount }" /></h5><i class="bi bi-person-badge-fill"></i>
                  </div>
                </div>
              </div>
            </div>
            </a>
          </div>   
          <div class="col" >
            <a href="#" class="text-decoration-none">
            <div class="card shadow "  >
              <div class="card-body text-dark">
                <div class="row">
                  <div class="col-sm-12"><h5>Books</h5></div>
                  <div class="col-sm-12 d-flex justify-content-between text-center">
                    <h5><c:out value="${bookCount }"/></h5><i class="bi bi-book"></i>
                  </div>
                </div>
              </div>
            </div>
            </a>
          </div>   
          <div class="col" >
            <a href="#" class="text-decoration-none">
            <div class="card shadow "  >
              <div class="card-body text-dark">
                <div class="row">
                  <div class="col-sm-12"><h5>Book Categories</h5></div>
                  <div class="col-sm-12 d-flex justify-content-between text-center">
                    <h5><c:out value="${categoryCount }"/></h5><i class="bi bi-people"></i>
                  </div>
                </div>
              </div>
            </div>
            </a>
          </div>   
            
        </div>
        <div class="row">
          <div class="col-12">  
          </div>
        </div>
    </div>
    <div class="container">
    	<div class="row row-cols-1 row-cols-sm-2">
    		<div class="col">
    			<div class="card">
    				<div class="card-header bg-dark text-light">Top Authors</div>
	    			<div class="card-body">
	    				<table class="table">
						  <thead>
						    <tr> 
						      <th scope="col">Author</th>
						      <th scope="col">Number of Books</th>
						      <th scope="col">Books Loaned</th>
						    </tr>
						  </thead>
						  <tbody class="table-group-divider">
						     <c:forEach  var="li" items="${li}"> 
                      <tr> 
                          <td><c:out value="${li.author }"></c:out></td>
                          <td><c:out value="${li.bookCount }"></c:out></td>
                          <td><c:out value="${li.loanedBookCount }"></c:out></td>  
                      </tr>
                      </c:forEach>
						    
						  </tbody>
						</table>
	    			</div>
    			</div>
    		</div>
    		<div class="col">
    			<div class="card">
    				<div class="card-header bg-dark text-light">Top Books</div>
	    			<div class="card-body">
	    				<table class="table">
						  <thead>
						    <tr> 
						      <th scope="col">Book</th>
						      <th scope="col">Author</th>
						      <th scope="col">Publication Date</th>
						    </tr>
						  </thead>
						  <tbody class="table-group-divider">
						    <c:forEach  var="book" items="${listBook}"> 
                      <tr> 
                          <td><c:out value="${book.title }"></c:out></td>
                          <td><c:out value="${book.author }"></c:out></td>
                          <td><c:out value="${book.publication_date }"></c:out></td>  
                      </tr>
                      </c:forEach> 
						  </tbody>
						</table>
	    			</div>
    			</div>
    		</div>
    		<div class="col">
    			<div class="card">
    				<div class="card-header bg-dark text-light">Books per Category</div>
	    			<div class="card-body">
	    				<table class="table">
						  <thead>
						    <tr> 
						      <th scope="col">Category</th>
						      <th scope="col">Number of Books</th> 
						    </tr>
						  </thead>
						  <tbody class="table-group-divider">
						     <c:forEach  var="lbc" items="${lbc}"> 
                      <tr>  
                          <td><c:out value="${lbc.category }"></c:out></td>
                          <td><c:out value="${lbc.bookCount }"></c:out></td>  
                      </tr>
                      </c:forEach>
						    
						  </tbody>
						</table>
	    			</div>
    			</div>
    		</div>
    	</div>
    </div>
</main>
<%@ include file="Layout/Footer.jsp"  %>