package com.Training.BasicTasks;

import java.util.Scanner;

public class CharacterCheck {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the character to check: ");
		
		char c=sc.next().charAt(0);
		
		if((c>=65 && c<=90) ||( c>=97 && c<=122)) {
			System.out.println(c+" is a Alphabet");
		}
		else if(c>=48 && c<=57 ) {
			System.out.println(c+" is a digit");
		}
		else {
			System.out.println(c+" is a special character");
		}
		sc.close();
	}

}
