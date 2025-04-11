package com.Training.Collections;

import java.util.Scanner;


public class StudentManagementSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		
		
		System.out.println("1. Add a student");
		System.out.println("2. Remove a student");
		System.out.println("3. Search for a student");
		System.out.println("4. Display all students");
		System.out.println("5. Add a course");
		System.out.println("6. Remove a course");
		System.out.println("7. Display all courses");
		System.out.println("8. Exit");
		
		int choice=sc.nextInt();
		boolean flag=true;
		while(flag) {
			switch(choice) {
			case 1:
				
			
			case 2:
				
			case 3:
				
			case 4:
				
			case 5:
				
			case 6:
				
			case 7:
			
				
			case 8:
				flag=false;
				
			default :
				System.out.println("Enter a valid option");
		}
	}
	}
}
