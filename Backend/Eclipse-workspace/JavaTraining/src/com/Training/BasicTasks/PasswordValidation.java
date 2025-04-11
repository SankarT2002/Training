package com.Training.BasicTasks;

import java.util.Scanner;

public class PasswordValidation {
	
	public static boolean Passwordvalid(String password) {
		
		boolean hasupper=false,hasdigit=false,hasspecial=false;
		String special="!@#$%&*";
		if(password.length()<8) {
			return false;
		}
		for(char ch:password.toCharArray()) {
		if(Character.isUpperCase(ch)) {
			hasupper=true;
		}
		if(Character.isDigit(ch)) {
			hasdigit=true;
		}
		if(special.contains(String.valueOf(ch))) {
			hasspecial=true;
		}
		}
		return hasupper && hasdigit && hasspecial;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the password to check: ");
		String password=sc.nextLine();
		
		System.out.println("Password: " + password + " - " + Passwordvalid(password));
		
		sc.close();
	}

}
