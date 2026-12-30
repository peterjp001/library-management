<%@ include file="Layout/Header.jsp"  %>
<%@ include file="Layout/Navbar.jsp"  %>
	 <main class="mt-2">
    <div class="container p-2">
        <div class="row  ">
            <div class="col-md-12 fw-bold  fs-3 rounded  text-light bg-dark">
                Loan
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
        <div class="container p-2"> 
   			<div class="row">
   				<div class="col-sm-6">
   					<div class="card">
		   		<div class="card-header">Book Information</div>
		   		   <div class="card-body"> 
						      <div class="modal-body">
						      		<input type="hidden">
							           <div class="row g-3 mb-3">
									  <div class="col">
									  <label>Title</label><br>
									    <input type="text" class="form-control"  disabled value="${bookData.title}"   >
									  </div>
									  <div class="col">
									  <label>Author</label><br>
									    <input type="text" class="form-control" disabled value="${bookData.author}"   >
									  </div>
								  </div> 
								  <div class="row g-3 mb-3">
									  <div class="col">
									  <label>Category</label><br>
									      <input type="text" class="form-control" disabled value="${bookData.category}"  >
									  </div>
									  <div class="col">
									  <label>Condition</label><br>
									    <input type="text" class="form-control" disabled value="${bookData.book_condition}"  >
									  </div>
								  </div> 
								  <div class="row g-3 mb-3">
									  <div class="col">
									  <label>Publication Date</label><br>
									    <input type="date" class="form-control" disabled  value="${bookData.publication_date}">
									  </div>
									  <div class="col">
									  <label>Quantity</label><br>
									    <input type="number" class="form-control" disabled value="${bookData.quantity}">
									  </div>
								  </div>
								   <div class="row g-3 mb-3">
									  <div class="col"> 
									  <label>Summary</label><br>
									    <textarea  style="height: 200px" disabled class="form-control" ><c:out value="${bookData.summary}"></c:out></textarea>
									  </div> 
								  </div>  
						      </div> 
		   			</div>
		   		</div>
		   		
   				</div>
   				<div class="col-sm-6">
   					<div class="card">
		   		<div class="card-header">Member Information</div>
		   		   <div class="card-body">
		   				<form   method="POST">
						      <div class="modal-body">
					      		 <div class="mb-3">
					      		 <input type="hidden" name = "bookId" value="${bookData.id}">
					      		 <input type="hidden" name = "quantity" value="${bookData.quantity}">
								    <input type="text" class="form-control" placeholder="Last Name" name="last_name"  >
								  </div>
								  <div class="mb-3">
								    <input type="text" class="form-control" placeholder="First Name"   name="first_name">
								  </div>
								  <div class="mb-3">
									    <input type="text" class="form-control" placeholder="Phone"   name="phone">
									  </div> 
								<div class="mb-3">
								<label>Loan Date</label><br>
								    <input type="date" class="form-control" name="loan_date">
								  </div> 
								  <div class="mb-3">
								  <label>Return Date</label><br>
								    <input type="date" class="form-control" name="return_date">
								  </div> 
						      </div> 
						      <div class="modal-footer"> 
						        <button type="submit" class="btn btn-primary">Save</button>
						      </div>
						      </form>	
		   			</div>
		   		</div>
		   		
   				</div>
   			</div>
   				 
   		</div>
    </div>
</main>
<%@ include file="Layout/Footer.jsp"  %>