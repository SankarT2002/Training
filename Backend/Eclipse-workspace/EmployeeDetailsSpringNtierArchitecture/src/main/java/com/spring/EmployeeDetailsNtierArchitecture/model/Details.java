package com.spring.EmployeeDetailsNtierArchitecture.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name="employeedetailsNtier")
public class Details {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String name;
	private String email;
	private int id;
	private int age;
	private String position;
	private long mobileno;
	
	public Details() {
		super();
	}
	public Details(String name, String email, int id, int age, String position, long mobileno) {
		super();
		this.name = name;
		this.email = email;
		this.id = id;
		this.age = age;
		this.position = position;
		this.mobileno = mobileno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getPosition() {
		return position;
	}
	public void setPosition(String position) {
		this.position = position;
	}
	public long getMobileno() {
		return mobileno;
	}
	public void setMobileno(long mobileno) {
		this.mobileno = mobileno;
	}
	@Override
	public String toString() {
		return "Details [name=" + name + ", email=" + email + ", id=" + id + ", age=" + age + ", position=" + position
				+ ", mobileno=" + mobileno + "]";
	}
}
