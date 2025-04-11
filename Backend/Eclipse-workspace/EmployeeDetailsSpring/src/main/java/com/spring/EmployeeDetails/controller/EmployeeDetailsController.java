package com.spring.EmployeeDetails.controller;


import java.util.List;

import javax.sql.DataSource;

import java.sql.*;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.spring.EmployeeDetails.model.Details;



@Controller
@RequestMapping("/employee")
public class EmployeeDetailsController {
	
	 @Autowired
	  private JdbcTemplate jdbcTemplate;
	 
	 @Autowired
	  private DataSource dataSource;
	 
	 
	@GetMapping("/home")
	public String home() {
		return"index";
	}
	
	@GetMapping("/addform")
	public String details() {
		return "employeedetails";
	}
	
	
	@PostMapping("/adddetails")
	public String addDetails(@RequestParam("efullname") String name,@RequestParam("eemail") String email,@RequestParam("eemployeeid") int empid,
		@RequestParam("eage") int age,@RequestParam("eposition") String position,@RequestParam("emobileno")	long mobileno, Model model) {
		
		String sql="INSERT INTO EmployeeDetails(fullname,email,employeeId,age,position,mobileno) VALUES(?,?,?,?,?,?)";
		jdbcTemplate.update(sql,name,email,empid,age,position,mobileno);
		
		return  "redirect:/employee/addform";	
	}
	
	@GetMapping("/Details")
	public String viewDetails(Model model) {
		
		List<Details> employee=new java.util.ArrayList<Details>();
		String sqldata="SELECT * FROM EmployeeDetails";
		
		 try (Connection connection = dataSource.getConnection();
	             Statement stmt = connection.createStatement();
	             ResultSet rs = stmt.executeQuery(sqldata)) {
	
			 while(rs.next()) {
				 employee.add(new Details(
		
					    rs.getString("fullname"),
	                    rs.getString("email"),
	                    rs.getInt("employeeId"),
	                    rs.getInt("age"),
	                    rs.getString("position"),
	                    rs.getLong("mobileNo")
	                    
	                    ));
		}
		 }
		 catch (SQLException e) {
	            e.printStackTrace();
		
	}
		 
		 model.addAttribute("employees",employee);
		 return "DetailsDisplay";
}
}
