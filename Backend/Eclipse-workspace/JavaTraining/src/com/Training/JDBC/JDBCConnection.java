package com.Training.JDBC;

import java.sql.*;


public class JDBCConnection {

	public static void main(String[] args) throws SQLException {
		
		 try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		 String URL = "jdbc:mysql://localhost:3306/moviesdemo";
		 String username = "root";
		 String password = "Sankar@2002";
		 
			Connection con=DriverManager.getConnection(URL, username, password);
			
			Statement st=con.createStatement();
	
			ResultSet rs =st.executeQuery("select * from movies");
			
			while (rs.next()) {
				System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3));
			}
	}

}
