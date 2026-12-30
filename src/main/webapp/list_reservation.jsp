<%@ include file="Layout/Header.jsp"  %>
<%@ include file="Layout/Navbar.jsp"  %>
	 <main class="mt-2">
    <div class="container-fluid py-2">
        <div class="row d-flex justify-content-center ">
           <div class="col-md-12 fw-bold text-light bg-dark">
               <h3>Reservation List</h3> 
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
           <div class="card-header"><a href="/biblio/export?report=listReservation" target="_blank" class="btn btn-sm btn-primary">Export Reservation Report</a> </div>
              <div class="card-body"> 
                <table id="example" class="table" style="width:100%">
                  <thead> 
                      <tr> 
                          <th>Member</th>
                          <th>Phone</th> 
                          <th>Address</th>
                          <th>Book Title</th>
                          <th>Author</th> 
                          <th>Quantity</th>  
                          <th>Option</th>
                      </tr>
                  </thead> 
                  <tbody>
                   	  <c:forEach  var="resData" items="${listRes}"> 
                      <tr> 
                          <td><c:out value="${resData.last_name } ${resData.first_name }" /></td>
                          <td><c:out value="${resData.phone }"></c:out></td> 
                          <td><c:out value="${resData.address }"></c:out></td>
                          <td><c:out value="${resData.title }"></c:out></td>
                          <td><c:out value="${resData.author }"></c:out></td> 
                        <td><c:out value="${resData.quantity }"></c:out></td> 
                          <td>
                          	 <c:choose>
							  <c:when test="${resData.quantity >=10}">
							     <a href="loan?id=${resData.bookId}" class="btn btn-sm btn-primary">Lend</a>
							  </c:when>
							  <c:when test="${resData.quantity < 10}">
							    <span class="badge bg-warning">Pending</span>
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