package com.Training.BasicTasks;
import java.util.*;

public class Votingsystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int partyA=0,partyB=0,partyC=0,nota=0;
		System.out.println("No of canditate to vote: ");
		int voters=sc.nextInt();
		sc.nextLine();
		
		for(int i=1;i<=voters;i++) {
		System.out.println("Enter your choice: ");
		String choice=sc.nextLine();
		
		if(choice.equalsIgnoreCase("A")) {
			partyA++;
		}
		else if(choice.equalsIgnoreCase("B")){
			partyB++;
		}
		else if(choice.equalsIgnoreCase("C")) {
			partyC++;
		}
		else {
			nota++;
		}
		}
		
		System.out.println("Total Voters:"+voters);
		System.out.println("party A Voters:"+partyA);
		System.out.println("party B Voters:"+partyB);
		System.out.println("party C Voters:"+partyC);
		System.out.println("nota Voters:"+nota);
		
		String result=(partyA > partyB  && partyA > partyC)?("The winner is Party A"):
			(partyB > partyA  && partyB > partyC)?("The winner is Party B"):
				(partyC > partyA  && partyC > partyB)?("The winner is Party C"):"Tie"
				;
		
		System.out.println("Final Winner: "+result);
		
		sc.close();
		
	}

}
