package com.Training.Oops;
import java.util.*;

class Person{
	String name;
	String eMail;
	String phoneNumber;
	Studies s;
	Address a;
	Vechile v;
	
	public Person() {
		
	}

	public Person(String name, String eMail, String phoneNumber, Studies s, Address a, Vechile v) {
		
		this.name = name;
		this.eMail = eMail;
		this.phoneNumber = phoneNumber;
		this.s = s;
		this.a = a;
		this.v = v;
	}	
}

class Studies{
	int tenthMark;
	int twelthMark;
	String Course;
	double collegeCGPA;
	
	public Studies() {
		
	}
	
	public Studies(int tenthMark, int twelthMark, String course, double collegeCGPA) {
		
		this.tenthMark = tenthMark;
		this.twelthMark = twelthMark;
		this.Course = course;
		this.collegeCGPA = collegeCGPA;
	}
}

class Address{
	int door_No;
	String location;
	String district;
	int pinCode;
	public Address() {
		
	}
	
	public Address(int door_No, String location, String district, int pinCode) {
		
		this.door_No = door_No;
		this.location = location;
		this.district = district;
		this.pinCode = pinCode;
	}
	
}

class Vechile{
	String vechile;
	String number;
	int yearPurchased;
	
	public Vechile() {
		
	}

	public Vechile(String vechile, String number, int yearPurchased) {
		
		this.vechile = vechile;
		this.number = number;
		this.yearPurchased = yearPurchased;
	}
	
}
public class CompositionExample {

	public static void main(String[] args) {
		
	Scanner sc=new Scanner(System.in);
	Studies s=new Studies(93,75,"Mechanical",8.36);
	Address a=new Address(234,"asdfgh","Erode",638154);
	Vechile v=new Vechile("Hero Honda","Tn 33 AQ 6049",2015);
	
	Person p=new Person("Sankar","sankar12345@gmail.com","9361365669",s,a,v);
	
	System.out.println("Name: "+p.name);
	System.out.println("E-Mail: "+p.eMail);
	System.out.println("Mobile Number: "+p.phoneNumber);
	
	System.out.println();
	
	System.out.println("10th Mark(%): "+p.s.tenthMark);
	System.out.println("12th Mark(%): "+p.s.twelthMark);
	System.out.println("Department: "+p.s.Course);
	System.out.println("CGPA (overall): "+p.s.collegeCGPA);
	
	System.out.println();
	
	System.out.println("Adress: "+p.a.door_No+", "+p.a.location+", "+p.a.district+", "+p.a.pinCode);
	
	System.out.println();
	
	System.out.println("Vechile: "+p.v.vechile);
	System.out.println("Vechile Number: "+p.v.number);
	System.out.println("Purchased year: "+p.v.yearPurchased);
	
	System.out.println("-------------------------------------------------------------------------------------------------");
	
	
	Studies ss=new Studies(95,80,"Mechanical",8.90);
	Address sa=new Address(20,"asdfgh","chennai",638150);
	Vechile sv=new Vechile("Pulsar","Tn 07 AQ 9568",2015);
	
	Person sp=new Person("Rohit","rohit12345@gmail.com","9361412549",ss,sa,sv);
	
	System.out.println("Name: "+sp.name);
	System.out.println("E-Mail: "+sp.eMail);
	System.out.println("Mobile Number: "+sp.phoneNumber);
	
	System.out.println();
	
	System.out.println("10th Mark(%): "+sp.s.tenthMark);
	System.out.println("12th Mark(%): "+sp.s.twelthMark);
	System.out.println("Department: "+sp.s.Course);
	System.out.println("CGPA (overall): "+sp.s.collegeCGPA);
	
	System.out.println();
	
	System.out.println("Adress: "+sp.a.door_No+", "+sp.a.location+", "+sp.a.district+", "+sp.a.pinCode);
	
	System.out.println();
	
	System.out.println("Vechile: "+sp.v.vechile);
	System.out.println("Vechile Number: "+sp.v.number);
	System.out.println("Purchased year: "+sp.v.yearPurchased);
	
	
	
	
	
	sc.close();
	}

}
