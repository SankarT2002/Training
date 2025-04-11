package com.Training.Practice;
import java.util.*;

public class Arrays {
	static int []newmark;
	public static int total(int [] a){
		int total=0;
		for (int i = 0; i < a.length;i++) {
			total=total+a[i];
		}
		return total;
	}
	
	public static double average(int[] a) {
		double average;
		average=total(newmark)/(a.length);
		return average;
	}
	
	public static void lowesthighest(int[] a){
		int temp=0;
		for (int i = 0; i < a.length; i++) {
			for (int j = i; j < a.length; j++) {
				if(a[i]>a[j]) {
				temp=a[i];
				a[i]=a[j];
				a[j]=temp;
				}
			}
		}
		
		System.out.println("Highest Mark: "+a[a.length-1]);
		System.out.println("Lowest Mark: "+a[0]);
	}
	
public static void even(int[] a) {
		System.out.println("Even marks ");
		for (int i = 0; i < a.length; i++) {
			if(a[i]%2==0) {
				System.out.print(a[i]+" ");
			}
		}
		System.out.println();
	}

public static void odd(int[] a){
	System.out.println("Odd marks: ");
		for (int j = 0; j < a.length; j++) {
			if(a[j]%2!=0) {
				System.out.print(a[j]+" ");
			}
		}
}

	
	public static void main(String []args) {
		Scanner sc=new Scanner(System.in);
		int [] marks=new int[5];
		
		System.out.println("Enter Your 10 th marks");
		
		for (int i = 0; i <marks.length; i++) {
			System.out.println("Enter your "+(i+1)+" mark: ");
			marks[i]=sc.nextInt();
		}
		System.out.println("Your Marks are added sucessfully");
		for (int i = 0; i < marks.length; i++) {
			System.out.print(marks[i]+"  ");
		}
		 System.out.println();
		newmark=marks;
		sc.close();
		System.out.println("Total: "+total(marks));
		
		System.out.println("Average: "+average(marks));
		
		lowesthighest(marks);
		
		even(marks);
		
		odd(marks);
	}
}
