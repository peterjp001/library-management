<%@ include file="Layout/Header.jsp"  %>
<%@ include file="Layout/Navbar.jsp"  %>
	 <main class="mt-2">
    <div class="container-fluid py-2">
        <div class="row d-flex justify-content-center ">
           <div class="col-md-12 fw-bold text-light bg-dark">
               <h3>Loan List</h3> 
           </div>
           
           <div class="col-sm-12 pt-2">
           		<c:if test="${not empty message}"> 
				   <div class="alert alert-${type} text-center alert-dismissible fade show" role="alert">
					  <strong>Operation successful!</strong> <c:out value="${message }" />
					  <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
					</div>
				</c:if>
           </div>
           
        </div>
        
        
        <div class="row pt-3">
          <div class="col-12 ">
            
            <div class="card">
           <div class="card-header"><a href="/biblio/export?report=listLoan" target="_blank" class="btn btn-sm btn-primary">Export Loan Report</a> </div>
              <div class="card-body"> 
                <table id="example" class="table" style="width:100%">
                  <thead> 
                      <tr> 
                          <th>Member</th>
                          <th>Phone</th> 
                          <th>Address</th>
                          <th>Book Title</th>
                          <th>Author</th>
                          <th>Loan Date</th>
                          <th>Return Date</th>
                          <th>Time Left</th> 
                          <th>Option</th>
                      </tr>
                  </thead> 
                  <tbody>
                   	  <c:forEach  var="loanData" items="${listLoan}"> 
                      <tr> 
                          <td><c:out value="${loanData.last_name } ${loanData.first_name }" /></td>
                          <td><c:out value="${loanData.phone }"></c:out></td> 
                          <td><c:out value="${loanData.address }"></c:out></td>
                          <td><c:out value="${loanData.title }"></c:out></td>
                          <td><c:out value="${loanData.author }"></c:out></td>
                          <td><c:out value="${loanData.loan_date }"></c:out></td>
                          <td><c:out value="${loanData.return_date }"></c:out></td>
                          <td> 
	                          <c:choose>
								  <c:when test="${loanData.daysLeft > 0}">
								    <span class="badge bg-success"><c:out value="${loanData.daysLeft} day(s)"/> </span>
								  </c:when>
								  <c:when test="${loanData.daysLeft <=0}">
								    <span class="badge bg-danger">Overdue</span>
								  </c:when>
							  </c:choose> 
                          </td> 
                          
                          <td>
                          	<form method="post">
                          	<input type="hidden" name = "loanId" value="${ loanData.loanId}"> 
                          	<input type="hidden" name = "bookId" value="${ loanData.bookId}"> 
                          	<input type="hidden" name = "quantity" value="${ loanData.quantity}"> 
                          		<button class="btn btn-primary btn-sm">Return</button>
                          	</form>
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