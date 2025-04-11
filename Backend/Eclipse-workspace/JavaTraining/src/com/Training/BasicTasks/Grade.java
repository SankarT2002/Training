package com.Training.BasicTasks;
import java.util.*;

public class Grade {
	public static void main(String[]args){
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Student's mark: ");
		int mark=sc.nextInt();
		
		if(mark>=90 && mark<=100){
			System.out.println("Grade:A");
		}
		else if(mark<90 && mark>=80){
			System.out.println("Grade:B");
		}
		else if(mark<80 && mark>=70){
			System.out.println("Grade:C");
		}
		else if(mark<70 && mark>=60){
			System.out.println("Grade:D");
		}
		else{
			System.out.println("Re-appear");
		}
		sc.close();
	}
}
