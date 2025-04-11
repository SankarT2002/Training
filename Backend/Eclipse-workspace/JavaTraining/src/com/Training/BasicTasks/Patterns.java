package com.Training.BasicTasks;
import java.util.*;

public class Patterns {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		int row=sc.nextInt();
		
	for(int i=1;i<=row;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
	}
		
		
		int rowd=sc.nextInt();
		for(int i=1;i<=rowd;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			for(int j=i-1;j>=1;j--) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		sc.close();
		}

}
