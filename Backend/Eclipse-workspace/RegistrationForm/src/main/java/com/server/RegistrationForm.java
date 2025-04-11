package com.server;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/register")
public class RegistrationForm extends HttpServlet { 
	private static final long serialVersionUID = 1L;
	
	private static String dburl="jdbc:mysql://localhost:3306/UserDB";
	private static String dbuser="root";
	private static String dbpass="Sankar@2002";
       
    
    public RegistrationForm() {
        super();
      
    }

	
	 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String fullname=request.getParameter("fullname");
		String email=request.getParameter("email");
		String username=request.getParameter("username");
		String password=request.getParameter("password");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection conn=DriverManager.getConnection(dburl, dbuser, dbpass);
			
			PreparedStatement pstmt=conn.prepareStatement("insert into users(fullname,email,username,password) values (?,?,?,?)");
			pstmt.setString(1,fullname);
			pstmt.setString(2,email);
			pstmt.setString(3,username);
			pstmt.setString(4,password);
			
		    pstmt.executeUpdate();
			
			System.out.println("Doneee!!!!");
			
			
			
//			String userData="select * from users";
//			
//			PreparedStatement stmt=conn.prepareStatement(userData);
//			
//			ResultSet rs1=stmt.executeQuery();
//			
//			HttpSession ses = request.getSession();
//			ses.setAttribute("resultset", rs1);
//			
			response.sendRedirect("success.jsp");
		
			conn.close();
			pstmt.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
