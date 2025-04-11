package com.Training.BasicTasks;
import java.util.*;
public class LargeandSmaller {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("No .of.numbers: ");
		int no=sc.nextInt();
		
		int[]numbers=new int[10];
		for(int i=0;i<no;i++) {
			numbers[i]=sc.nextInt();
		}
		for(int i=0;i<no-1;i++) {
			for(int j=1;j<no-i-1;j++) {
				if(numbers[j]>numbers[j+1]) {
					int temp=numbers[j];
					numbers[j]=numbers[j+1];
					numbers[j+1]=temp;
					
				}
			}
			
		}
		for(int i=0;i<no;i++) {
			System.out.print(numbers[i]+" ");
		}
		
System.out.println("Smallest number:"+ numbers[0]);
System.out.println("Largest number:"+ numbers[no-1]);

sc.close();
	}

}
