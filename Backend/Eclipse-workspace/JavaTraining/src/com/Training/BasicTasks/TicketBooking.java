package com.Training.BasicTasks;

import java.util.Scanner;

public class TicketBooking {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int available=100;
		int cost=0;
		System.out.println("Number of Tickets Available: "+available);
		
		System.out.println("Enter the Number of tickets to be booked: ");
		int tickets=sc.nextInt();
		if(tickets<=0) {
			System.out.println("Please enter a valid number of tickets for booking");
		}
		else if(tickets>available) {
			System.out.println(tickets+"Tickets Not Available");
			}
		else {
		for(int i=1;i<=tickets;i++) {
			cost=cost+150;
			available--;
		}
		}
	
		System.out.println("Total cost for "+tickets+" tickets : "+cost);
		System.out.println("Seats Available currently: "+available);
		sc.close();
	}

}
