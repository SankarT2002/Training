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
<title>Add your Employee details here</title>
</head>
<body>
<h2>Registration Form</h2>
    <form action="adddetails" method="post">
        <label>Full Name:</label>
        <input type="text" name="efullname" required><br><br>

        <label>Email:</label>
        <input type="email" name="eemail" required><br><br>
        
         <label>Employee -ID:</label>
        <input type="number" name="eemployeeid" required><br><br>

        <label>Age:</label>
        <input type="number" name="eage" required><br><br>

        <label>Position:</label>
        <input type="text" name="eposition" required><br><br>
        
        <label>Mobile.No:</label>
        <input type="number" name="emobileno" required><br><br>

        <input type="submit" value="submit">
    </form>
    
    <a href="/"><button>Go Back</button></a>
</body>
</html>