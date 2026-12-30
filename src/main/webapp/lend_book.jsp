<%@ include file="Layout/Header.jsp"  %>
<%@ include file="Layout/Navbar.jsp"  %>
	 <main class="mt-2">
    <div class="container p-2">
        <div class="row  ">
           <div class="col-md-12 fw-bold d-flex justify-content-between  rounded  text-light bg-dark">
               <h3>Loans / Reservations</h3> 
           </div>
           
           <div class="col-sm-12 pt-2">
           		<c:if test="${not empty message}"> 
				   <div class="alert alert-${type} text-center alert-dismissible fade show" role="alert">
					  <strong></strong> <c:out value="${message }" />
					  <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
					</div>
				</c:if>
           </div>
           
        </div>
        
        
        
        <div class="row pt-3">
          <div class="col-12 ">
            <c:if test="${not empty message}">
		   <div class="alert bg-${type} text-center text-light mt-2"><c:out value="${message }" /></div>
		</c:if>
            <div class="card">
            <div class="card-header d-flex justify-content-between">
            	
				<h3>Book List</h3>
				
            </div>
              <div class="card-body"> 
                <table id="example" class="table table-striped table-bordered nowrap" style="width:100%">
                  <thead>
                      <tr> 
                          <th>Title</th>
                          <th>Author</th>
                          <th>Publication Date</th>
                          <th>Category</th>
                          <th>Quantity</th>
                          <th>Condition</th>
                          <th>Option</th> 
                      </tr>
                  </thead> 
                  <tbody>
                   	  <c:forEach  var="book" items="${listBook}"> 
                      <tr> 
                          <td><c:out value="${book.title }"></c:out></td>
                          <td><c:out value="${book.author }"></c:out></td>
                          <td><c:out value="${book.publication_date }"></c:out></td>
                          <td><c:out value="${book.category }"></c:out></td>
                          <td><c:out value="${book.quantity }"></c:out></td>
                          <td><c:out value="${book.book_condition }"></c:out></td>
                          <td>
                          <c:choose>
							  <c:when test="${book.quantity >= 10}">
							     <a href="loan?id=${book.id}" class="btn btn-sm btn-primary">Lend</a>
							  </c:when>
							  <c:when test="${book.quantity > 0 && book.quantity < 10}">
							    <span class="badge bg-warning">On-site use only</span>
							  </c:when>
							  <c:when test="${book.quantity < 1 }">
							    <a href="reserve?id=${book.id}" class="btn btn-sm btn-success">Reserve</a>
							  </c:when>
						  </c:choose>
	                         
                          </td> 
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