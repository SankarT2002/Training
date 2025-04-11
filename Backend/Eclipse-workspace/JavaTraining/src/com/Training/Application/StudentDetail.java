package com.Training.Application;

import java.util.Scanner;

class Data{
	static int studentcount;
	static int max=100;
	static Scanner sc=new Scanner(System.in);
	String name;
	String rollNo;
	int []marks=new int[5];
	static Data []students =new Data[max];
	
	public Data(String name,String rollNo,int []marks) {
		this.name = name;
		this.rollNo = rollNo;
		this.marks = marks;
	}

	public Data() {
		
	}
	
public static void addStudent() {
	
	 if (studentcount >= max) {
	        System.out.println("Student limit reached. Cannot add more students.");
	        return;
	    }
		
		System.out.println("Enter the Student name: ");
		String name=sc.nextLine();
		
		
		System.out.println("Enter the Roll Number: ");	
		String rollNo=sc.nextLine();
	
		int []marks=new int[5];
		for (int i = 0; i <marks.length; i++) {
			 System.out.print("Subject " + (i + 1) + ": ");
	            marks[i] = sc.nextInt();
		}
		
		students[studentcount]=new Data(name,rollNo,marks);
		
		studentcount++;
		System.out.println("Student Details Added Sucessfully");
		
		}
	
	public static void displayDetails() {
		
		if(studentcount==0) {
			System.out.println("No student records available.");	
		}
		
		System.out.println("Student Details");
		System.out.println("----------------------------------");

			for (int i = 0; i < students.length; i++) {
		if(students[i]!=null) {
			System.out.println("Name : "+students[i].name);
			System.out.println("Roll.No: "+students[i].rollNo);
			System.out.println("----------------------------------");	
	}
		}
}
	public static void exitApp() {
	System.out.println("Thank You for using !!!!!!");
	System.out.println("____________________________________");
	}
	
}


public class StudentDetail{
	
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
	
	
	boolean flag=true;
	while(flag) {
		System.out.println("Student Count: "+Data.studentcount);
		
		System.out.println("Enter your choice  ");
		System.out.println("----------------------------------");
		
		System.out.println("1.Add Student Details ");	 
		System.out.println("2.Display Student Details");		
		System.out.println("3.Exit the Application");
		
		int choice=sc.nextInt();
		
		switch(choice) {
		case 1:
			Data.addStudent();
			break;
		case 2:
			Data.displayDetails();break;
		case 3:
			Data.exitApp();
			flag=false;
			break;
		default :
		System.err.println("!!!! Enter a valid choice and Try Again !!!!!");
		}
	}
	sc.close();
}

static {
	System.out.println("----------------------------------");
	System.out.println("Welcome to my Application");
	System.out.println("----------------------------------");
}

}

