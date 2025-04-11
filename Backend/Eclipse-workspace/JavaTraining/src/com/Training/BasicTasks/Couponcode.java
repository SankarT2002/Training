package com.Training.BasicTasks;

public class Couponcode {
	

	public static void main(String[] args) {
		
		int codelength=8;
		String code="";
		for(int i=0;i<codelength;i++) {
			
		 int choice=(int)(Math.random()*2);
		 
		 if(choice==0) {
			 int a=(int)(Math.random()*10); 
			 code=code+a;
		 }
		 else {
			 char coupon=(char)((int)(Math.random()*26+65));
			 code=code+coupon;
		 }
		
		}
		
		System.out.print("Your coupon code : "+code);

	}

}
