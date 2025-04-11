package com.Training.Practice;
import java.util.*;

class Details{
	String username;
	String mailid;
	String password;
	
	Details(String name,String mail,String pass){
		username=name;
		mailid=mail;
		password=pass;
	}
}

public class Constructor {
	

	public static void main(String[] args) {
		
		Details s=getdetails();
		Details a=getdetails();
		Details v=getdetails();
		
		System.out.printf("%-10s %-20s %-10s%n","Username","E-Mail","Password");
		System.out.println("_______________________________________________");
		
		System.out.printf("%-10s %-20s %-10s%n",s.username,s.mailid,s.password);
		System.out.println("_______________________________________________");
//		System.out.print(s.username);
//		System.out.print(s.mailid);
//		System.out.println(s.password);
		
		
		System.out.printf("%-10s %-20s %-10s%n",a.username,a.mailid,a.password);
		System.out.println("_______________________________________________");
//		System.out.print(a.username);
//		System.out.print(a.mailid);
//		System.out.println(a.password);
		
		System.out.printf("%-10s %-20s %-10s%n",v.username,v.mailid,v.password);
		System.out.println("_______________________________________________");
//		System.out.print(v.username);
//		System.out.print(v.mailid);
//		System.out.println(v.password);
		
	}
	public static Details getdetails() {
		Scanner sc=new Scanner(System.in);
		
		String username=sc.nextLine();
		String mailid=sc.nextLine();;
		String password=sc.nextLine();
		return new Details(username,mailid,password);
	
	}
	
	
}
