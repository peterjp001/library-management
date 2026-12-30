<%@ include file="Layout/Header.jsp"  %>
<%@ include file="Layout/Navbar.jsp"  %>
	 <main class="mt-2">
    <div class="container p-2">
        <div class="row  ">
           <div class="col-md-12 fw-bold d-flex justify-content-between  rounded  text-light bg-dark">
               <h3>Members</h3> <span>Total: <c:out value="${fn:length(listMember) }"></c:out></span>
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
            <div class="card">
            <div class="card-header d-flex justify-content-between">
            	<!-- Button trigger modal -->
				<div>
					<button type="button" class="btn btn-primary btn-sm" data-bs-toggle="modal" data-bs-target="#modelId">
					  Add Member
					</button>
					<a href="/biblio/export?report=listMember" target="_blank" class="btn btn-sm btn-primary">Export Member Report</a> 
				</div>
				
				<h3>Member List</h3>
				
				<!-- Modal -->
				<div class="modal fade" id="modelId" tabindex="-1" role="dialog" aria-labelledby="modelTitleId" aria-hidden="true">
				  <div class="modal-dialog modal-lg" role="document">
				    <div class="modal-content ">
				      <div class="modal-header ">
				        <h5 class="modal-title">Add a Member</h5>
				          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
				      </div>
				      <form method="post" action="/biblio/member">
				      <div class="modal-body">
				        <div class="row">
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="last_name" id=""  placeholder="Last Name"> 
								</div>
				        	</div>
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="first_name" id=""  placeholder="First Name"> 
								</div>
				        	</div>
				        </div>
				         <div class="row">
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="national_id" id=""  placeholder="National ID / Tax ID (CIN / NIF)"> 
								</div>
				        	</div>
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="date" class="form-control" name="birth_date" id=""  placeholder="Date of Birth"> 
								</div>
				        	</div>
				        </div>
				         <div class="row">
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="address" id=""  placeholder="Address"> 
								</div>
				        	</div>
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="phone" id=""  placeholder="Phone"> 
								</div>
				        	</div>
				        </div>
				         <div class="row">
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="email" id=""  placeholder="Email"> 
								</div>
				        	</div>
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="profession" id=""  placeholder="Profession"> 
								</div>
				        	</div>
				        </div>
				         <div class="row">
				        	<div class="col-sm-6">
				        		<div class="mb-3"> 
								  <input type="text" class="form-control" name="status" id=""  placeholder="Status"> 
								</div>
				        	</div>
				        	<div class="col-sm-6">
				        		 <div class="btn-group" role="group" aria-label="Basic checkbox toggle button group">
								    <input type="radio"  class="btn-check" name="gender" value="male" id="btncheck1" autocomplete="off">
								    <label class="btn btn-outline-primary" for="btncheck1">Male</label>
								  
								    <input type="radio" class="btn-check" name="gender" value="female"  id="btncheck2" autocomplete="off">
								    <label class="btn btn-outline-info" for="btncheck2">Female</label>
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
                          <th>LAST NAME</th>
                          <th>First Name</th>
                          <th>GENDER</th>
                          <th>EMAIL</th>
                          <th>ADDRESS</th>
                          <th>OCCUPATION</th>
                          <th>STATUS</th>
                          <th>OPTION</th>
                      </tr>
                  </thead>
                  <tbody>
                  <c:forEach  var="member" items="${listMember}"> 
                      <tr>
                          <td><c:out value="${member.id}"></c:out></td>
                          <td><c:out value="${member.last_name}"></c:out></td>
                          <td><c:out value="${member.first_name}"></c:out></td>
                          <td><c:out value="${member.gender}"></c:out></td>
                          <td><c:out value="${member.email}"></c:out></td>
                          <td><c:out value="${member.address}"></c:out></td>
                          <td><c:out value="${member.profession}"></c:out></td>
                          <td><c:out value="${member.status}"></c:out></td>
                          <td>
                          		<form method="get" action="/biblio/editMember">
                          		<input type="hidden" name="id" value="${member.id }" />
                          			<button type="submit" class="btn btn-sm btn-primary">More Info</button>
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