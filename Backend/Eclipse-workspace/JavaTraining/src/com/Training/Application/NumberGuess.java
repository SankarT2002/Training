package com.Training.Application;

import java.util.Scanner;

class Guess{
	
	 Scanner sc=new Scanner(System.in);
	 int attempts;
	 int[] guesses;
	 int userGuess;
	 int target;
	 
	 
	
	public Guess() {
		this.attempts =0;
		this.target = (int) (Math.random()*100+1);
		this.guesses = new int[10];
		
	}


	public void userguess(){
		
		while(attempts<10) {
			System.out.println("Enter your Guess: ");
			userGuess=sc.nextInt();
			this.guesses[attempts]=userGuess;
			if(target==userGuess) {
				attempts++;
				break;
				
			}
			else if(target>userGuess) {
				System.out.println("LOW!!!. Try Again");
			}
			else {
				System.out.println("HIGH!!!. Try Again");
			}
			attempts++;
		}	
		Displayguess();
		  
	}
	
	public void Displayguess(){
		
		System.out.println("Game Over!!!!");
		System.out.println("Target Number : "+this.target);
		
		System.out.println("No.of Guesses:"+this.attempts);
		System.out.println("----------------------------");
		for (int i = 0; i < this.guesses.length; i++) {
			if(this.guesses[i]!=0) {
			System.out.println("Your "+(i+1)+" Guess: "+guesses[i]);
			}
		}
		sc.close();
	}

}

public class NumberGuess {



	public static void main(String[] args) {
		
			Guess g=new Guess();
			g.userguess();
		}

	static {
		System.out.println("Welcome to the Number Guessing Game!!!!!");
		System.out.println("Guess a Number Between 1 and 100. You have 10 Attempts");
	}

}
