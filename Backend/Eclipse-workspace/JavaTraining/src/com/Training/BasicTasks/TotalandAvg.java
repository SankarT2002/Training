package com.Training.BasicTasks;
import java.util.*;
public class TotalandAvg {
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("No .of.Subjects: ");
		int total=0;
		int no=sc.nextInt();
		int[] marks=new int[10];
		for(int i=1;i<=no;i++) {
			marks[i]=sc.nextInt();
		}
		
		for(int i=1;i<=no;i++) {
			total=total+marks[i];
		}
		int avg=total/no;
		
		System.out.println("Total :"+total);
		System.out.println("Average :"+avg);
		sc.close();

	}
}
