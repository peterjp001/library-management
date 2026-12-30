<%@ include file="Layout/Header.jsp"  %>
<%@ include file="Layout/Navbar.jsp"  %>
	 <main class="mt-2">
    <div class="container p-2">
        <div class="row   ">
           <div class="col-md-12 py-3 fw-bold d-flex justify-content-between  rounded  text-light bg-dark">
               <h3>Member: <c:out value="${memberData.last_name }" /> <c:out value="${memberData.first_name}" /> </h3>
                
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
	        <form  method="post" action="">
	        	<div class="row">
	        	<div class="col-sm-6">
	        		<div class="mb-3"> 
	        			<label>Last Name</label>
					  <input type="text" class="form-control" name="last_name" id=""  value="${memberData.last_name }"> 
					</div>
	        	</div>
	        	<div class="col-sm-6">
	        		<div class="mb-3"> 
	        			<label>First Name</label>
					  <input type="text" class="form-control" name="first_name" id=""  value="${memberData.first_name }"> 
					</div>
	        	</div>
	        </div>
	         <div class="row">
	        	<div class="col-sm-6">
	        		<div class="mb-3">
	        			<label>National ID / Tax ID (CIN / NIF)</label> 
					  <input type="text" class="form-control" name="national_id" id=""  value="${memberData.national_id }"> 
					</div>
	        	</div>
	        	<div class="col-sm-6">
	        		<div class="mb-3"> 
	        			<label>Date of Birth</label>
					  <input type="date" class="form-control" name="birth_date" id=""  value="${memberData.birth_date }"> 
					</div>
	        	</div>
	        </div>
	         <div class="row">
	        	<div class="col-sm-6">
	        		<div class="mb-3"> 
	        			<label>Address</label>
					  <input type="text" class="form-control" name="address" id=""  value="${memberData.address }"> 
					</div>
	        	</div>
	        	<div class="col-sm-6">
	        		<div class="mb-3"> 
	        		<label>Phone</label>
					  <input type="text" class="form-control" name="phone" id=""  value="${memberData.phone }"> 
					</div>
	        	</div>
	        </div>
	         <div class="row">
	        	<div class="col-sm-6">
	        		<div class="mb-3"> 
	        		<label>Email</label>
					  <input type="text" class="form-control" name="email" id=""  value="${memberData.email }"> 
					</div>
	        	</div>
	        	<div class="col-sm-6">
	        		<div class="mb-3"> 
	        		<label>Profession</label>
					  <input type="text" class="form-control" name="profession" id=""  value="${memberData.profession }"> 
					</div>
	        	</div>
	        </div>
	         <div class="row">
	        	<div class="col-sm-6">
	        		<div class="mb-3">
	        		<label>Status</label> 
					  <input type="text" class="form-control" name="status" id=""  value="${memberData.status}"> 
					</div>
	        	</div>
	        	<div class="col-sm-6">
	        	<label>Gender</label><br>
	        		 <div class="btn-group" role="group" aria-label="Basic checkbox toggle button group">
					    <input type="radio" ${memberData.gender == 'male' ? 'checked' : '' }  class="btn-check" name="gender" value="male" id="btncheck1" autocomplete="off">
					    <label class="btn btn-outline-primary" for="btncheck1">Male</label>
					  
					    <input type="radio" ${memberData.gender == 'female' ? 'checked' : '' } class="btn-check" name="gender" value="female"  id="btncheck2" autocomplete="off">
					    <label class="btn btn-outline-info" for="btncheck2">Female</label>
					  </div>
	        	</div>
	        </div>
	        <div class="row ">
	        	<div class="col-sm-12 ">
	        		<button class="btn btn-primary" type="submit">Update</button>
	        	</div>
	        </div>
	        </form>

	    </div>
    </div>
</main>
<%@ include file="Layout/Footer.jsp"  %>