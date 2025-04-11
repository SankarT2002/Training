<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="com.spring.EmployeeDetailsNtierArchitecture.model.Details"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Details</title>
</head>
<body>
<h2>Employee Details</h2>

<table border="1">

<thead>
<tr>
<th>Name</th>
<th>E-Mail</th>
<th>Empolyee-ID</th>
<th>Age</th>
<th>Position</th>
<th>Mobile.No</th>
</tr>
</thead>

<tbody>
<%List<Details> employees=(List<Details>)request.getAttribute("employees");
if(employees!=null){
	for(Details emp :employees){
%>
<tr>
	 <td><%= emp.getName() %></td>
                <td><%= emp.getEmail() %></td>
                <td><%= emp.getId() %></td>
                <td><%= emp.getAge() %></td>
                <td><%= emp.getPosition() %></td>
                <td><%= emp.getMobileno() %></td>
</tr>
<%}
	}
	else{
	%>
	 <tr><td colspan="6">No Employee Data Found</td></tr>
<%
	 }
%>
</tbody>
</table>
			<p>
			<a href="employeedetails.jsp">Go Back</a>
		</p>
</body>
</html>