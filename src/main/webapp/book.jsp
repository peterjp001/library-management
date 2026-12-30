<%@ include file="Layout/Header.jsp"  %>
<%@ include file="Layout/Navbar.jsp"  %>
	 <main class="mt-2">
    <div class="container p-2">
        <div class="row shadow ">
           <div class="col-md-12 fw-bold d-flex justify-content-between  rounded  text-light bg-dark">
               <h3>Books</h3> 
           </div>
        </div>
        
        <div class="row row-cols-1 row-cols-sm-2 pt-3  row-cols-lg-3  mb-3">
          <div class="col" >
            <a href="#" class="text-decoration-none">
            <div class="card shadow">
              <div class="card-body text-dark">
                <div class="row">
                  <div class="col-sm-12"><h5>Books</h5></div>
                  <div class="col-sm-12 d-flex justify-content-between text-center">
                    <h5><c:out value="${fn:length(listBook) }"></c:out></h5><i class="bi bi-people"></i>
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
                  <div class="col-sm-12"><h5>Categories</h5></div>
                  <div class="col-sm-12 d-flex justify-content-between text-center">
                    <h5><c:out value="${categoryCount }"/></h5><i class="bi bi-person-badge-fill"></i>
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
                    <h5><c:out value="${authorCount }"/></h5><i class="bi bi-book"></i>
                  </div>
                </div>
              </div>
            </div>
            </a>
          </div>     
            
        </div>
        <div class="row pt-3">
        <div class="col-sm-12 pt-2">
           		<c:if test="${not empty message}"> 
				   <div class="alert alert-${type} text-center alert-dismissible fade show" role="alert">
					  <strong></strong> <c:out value="${message }" />
					  <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
					</div>
				</c:if>
           </div>
          <div class="col-12 ">
            
            <div class="card">
            <div class="card-header ">
            
            	<!-- Button trigger modal -->
				<button type="button" class="btn btn-primary btn-sm" data-bs-toggle="modal" data-bs-target="#modelId">
				  Add Book
				</button>
				<a href="/biblio/export?report=listBook" target="_blank" class="btn btn-sm btn-primary">Export Book Report</a> 
				 
				<!-- Modal -->
				<div class="modal fade" id="modelId" tabindex="-1" role="dialog" aria-labelledby="modelTitleId" aria-hidden="true">
				  <div class="modal-dialog modal-lg" role="document">
				    <div class="modal-content ">
				      <div class="modal-header ">
				        <h5 class="modal-title">Add a Book</h5>
				          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
				      </div>
				      <form method="post" action="">
				      <div class="modal-body">
				        <div class="row">
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="title" id="" aria-describedby="emailHelpId" placeholder="Title"> 
								</div>
				        	</div>
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="author" id="" aria-describedby="emailHelpId" placeholder="Author"> 
								</div>
				        	</div>
				        </div> 
				         <div class="row">
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
				        		<label>Publication Date</label>
								  <input type="date" class="form-control" name="publication_date" id="" aria-describedby="emailHelpId"  > 
								</div>
				        	</div>
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="category" id="" aria-describedby="emailHelpId" placeholder="Category"> 
								</div>
				        	</div>
				        </div> 
				         <div class="row">
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="number" class="form-control" name="quantity" id="" aria-describedby="emailHelpId" placeholder="Quantity"> 
								</div>
				        	</div>
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="book_condition" id="" aria-describedby="emailHelpId" placeholder="Condition"> 
								</div>
				        	</div>
				        </div> 
				         <div class="row">
				        	 
				        	<div class="col-sm-12">
				        		<div class="mb-3"> 
								  <textarea class="form-control" name="summary" id="" rows="3" placeholder="Book summary"></textarea>
								</div>
				        	</div>
				        </div> 

				      </div>
				      <div class="modal-footer">
				        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
				        <button type="submit" class="btn btn-primary">Save</button>
				      </div>
				      </form>
				    </div>
				  </div>
				</div>
            </div>
              <div class="card-body"> 
                <table id="example" class="table table-striped table-bordered nowrap" style="width:100%">
                  <thead>
                      <tr>
                          <th>#ID</th>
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
                          <td><c:out value="${book.id }"></c:out></td>
                          <td><c:out value="${book.title }"></c:out></td>
                          <td><c:out value="${book.author }"></c:out></td>
                          <td><c:out value="${book.publication_date }"></c:out></td>
                          <td><c:out value="${book.category }"></c:out></td>
                          <td><c:out value="${book.quantity }"></c:out></td>
                          <td><c:out value="${book.book_condition }"></c:out></td>
                          <td>
                          	<a href="editBook?id=${book.id}" class="btn btn-sm btn-primary">More Info</a>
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