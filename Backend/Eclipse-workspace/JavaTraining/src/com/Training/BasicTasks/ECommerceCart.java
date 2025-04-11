package com.Training.BasicTasks;

import java.util.Scanner;


class Cart{
	static int itemsCount=0;
	static int max=100;
	static Scanner sc=new Scanner(System.in);
	static String itemName;
	static double itemcost;
	static Cart []items=new Cart[max];
	
	public Cart(String itemName, double itemcost) {
		this.itemName = itemName;
		this.itemcost = itemcost;
	}

	public Cart() {
		
	}
	
	public static void Additems() {
		
			
			 if (itemsCount >= max) {
			        System.out.println("Student limit reached. Cannot add more students.");
			        return;
			    }
				
				System.out.println("Enter the item name to add: ");
				String name=sc.nextLine();
				
				items[itemsCount]=new Cart(itemName, itemcost);
				
				itemsCount++;
				System.out.println("Item added to cart !!!");
	}
	
	public static void Removeitems () {
		
		
	}
	
	public static void itemscost() {
		
		double total=0;
		if(itemsCount==0) {
			System.out.println("Your cart is empty.....");
			return;
		}
		for(int i=0;i<itemsCount;i++) {
			System.out.println((i + 1) + ". " + items[i].itemName + " - $" + items[i].itemcost);
			total=total+itemcost;
		}
		
		System.out.println("your Total cost: "+total);
	}
}

public class ECommerceCart {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		
		boolean flag=true;
		while(flag) {
			System.out.println("Current items in the cart: "+Cart.itemsCount);
			
			System.out.println("Enter your choice  ");
			System.out.println("----------------------------------");
			
			System.out.println("1.Add items ");	 
			System.out.println("2.Remove items ");		
			System.out.println("3.Show the items and cost ");
			System.out.println("4.Exit ");
			
			
			int choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				Cart.Additems();
				break;
			case 2:
				Cart.Removeitems();break;
			case 3:
				Cart.itemscost();
				break;
			case 4:
				flag=false;
				System.out.println("You Cart closed");
				break;
			default :
			System.err.println("!!!! Enter a valid choice and Try Again !!!!!");
			}
		}
		sc.close();
	}

	static {
		System.out.println("----------------------------------");
		System.out.println("Welcome to my Cart");
		System.out.println("----------------------------------");
	}


	}

