<%@ include file="Layout/Header.jsp"  %>
<%@ include file="Layout/Navbar.jsp"  %>
	 <main class="mt-2">
    <div class="container p-2">
        <div class="row   ">
           <div class="col-md-12 fw-bold d-flex justify-content-between  rounded  text-light bg-dark">
               <h3>Book: <c:out value="${bookData.title }" /> </h3>  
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
        <div class="modal-body">
	       <form method="post" action="" accept-charset="character_set"> 
	       <input type="hidden" name="id" value="${bookData.id }">
		        <div class="row">
		        	<div class="col-sm-6">
		        		<div class="mb-3"> 
		        		<label>Title</label>
						  <input type="text" class="form-control" name="title"  value="${bookData.title }"> 
						</div>
		        	</div>
		        	<div class="col-sm-6">
		        		<div class="mb-3"> 
		        		<label>Author</label>
						  <input type="text" class="form-control" name="author" value="${bookData.author }"> 
						</div>
		        	</div>
		        </div> 
		         <div class="row">
		        	<div class="col-sm-6">
		        		<div class="mb-3"> 
		        		<label>Publication Date</label>
						  <input type="date" class="form-control" name="publication_date" value="${bookData.publication_date }"   > 
						</div>
		        	</div>
		        	<div class="col-sm-6">
		        		<div class="mb-3"> 
		        		<label>Category</label>
						  <input type="text" class="form-control" name="category"  value="${bookData.category }"> 
						</div>
		        	</div>
		        </div> 
		         <div class="row">
		        	<div class="col-sm-6">
		        		<div class="mb-3">
		        		<label>Quantity</label> 
						  <input type="number" class="form-control" name="quantity"  value="${bookData.quantity }"> 
						</div>
		        	</div>
		        	<div class="col-sm-6">
		        		<div class="mb-3"> 
		        		<label>Condition</label>
						  <input type="text" class="form-control" name="book_condition"  value="${bookData.book_condition }"> 
						</div>
		        	</div>
		        </div> 
		         <div class="row">
		        	 
		        	<div class="col-sm-12">
		        		<div class="mb-3"> 
		        		<label>Summary</label>
						  <textarea class="form-control" name="summary" id="" rows="6" placeholder="Book summary"><c:out value="${bookData.summary }"/></textarea>
						</div>
		        	</div>
		        </div> 
		 
		      <div class="modal-footer"> 
		        <button type="submit" class="btn btn-primary">Update</button>
		      </div>
		    </form>

	    </div>
    </div>
</main>
<%@ include file="Layout/Footer.jsp"  %>