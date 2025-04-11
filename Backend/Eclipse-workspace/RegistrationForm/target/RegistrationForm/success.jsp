<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.ResultSet"%>
<%@ page import="java.sql.SQLException"%>
<%@ page import="java.sql.PreparedStatement"%>
<%@ page import="java.sql.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registered user Details</title>
</head>
<body>
	<h2>Registration Successful!!</h2>

	<table border="1">
		<tr>
			<th>FullName</th>
			<th>E-Mail</th>
			<th>UserName</th>
		</tr>

		<%
		 String dburl="jdbc:mysql://localhost:3306/UserDB";
		 String dbuser="root";
		 String dbpass="Sankar@2002";
		Connection conn=DriverManager.getConnection(dburl, dbuser, dbpass);
		
		String userData="select * from users";
		
		PreparedStatement stmt=conn.prepareStatement(userData);
		
		ResultSet rs1=stmt.executeQuery();
		
		ResultSet rs = (ResultSet) session.getAttribute("resultSet");

		try {
			if (rs != null) {
				while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getString("fullname")%></td>
			<td><%=rs.getString("email")%></td>
			<td><%=rs.getString("username")%></td>
		</tr>
		<%
		}
		} else {
		%>
		<tr>
			<td colspan="3">No users registered yet.</td>
		</tr>
		<%
		}
		} catch (SQLException e) {
		e.printStackTrace();
		}
		%>

		<p>
			<a href="index.jsp">Go Back</a>
		</p>
	</table>
</body>
</html>