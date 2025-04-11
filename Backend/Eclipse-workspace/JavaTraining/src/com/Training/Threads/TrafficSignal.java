package com.Training.Threads;


class TrafficThread extends Thread{
	
	private  String signalLight="red";
	
	public synchronized void changeSignal() {
		while(true) {
			try {
			System.out.println("Current Signal: "+signalLight);
			
			if(signalLight.equals("red")) {
				Thread.sleep(5000);
				signalLight="green";
				
				System.out.println("Signal turned GREEN. Cars can move.");
				notifyAll();
				} 
			else {
				Thread.sleep(5000);
				signalLight="red";
				System.out.println("Signal turned RED. Cars must stop.");
			}
			Thread.sleep(1000);
			}catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	
	public synchronized void waitForGreen() throws InterruptedException {
		while(!signalLight.equals("green")) {
			System.out.println(Thread.currentThread().getName() + " is waiting for GREEN...");
			wait();
		}
        System.out.println(Thread.currentThread().getName() + " detected GREEN light! 🚗");
	}
	public void run() {
		changeSignal();
	}
		
	}

class Car extends Thread{
	private String car;
	private TrafficThread signal;
	
	
	
	public Car(String car, TrafficThread signal) {
		this.car = car;
		this.signal = signal;
	}



	public void run() {
		 System.out.println(car + " thread started.");
		while(true) {
				try {
					System.out.println(car + " is about to call waitForGreen()...");
					signal.waitForGreen();
					System.out.println(car+" is moving");
					
					Thread.sleep(5000);
				}catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		
	}
	
public class TrafficSignal {

	public static void main(String[] args) {
		TrafficThread signal=new TrafficThread();
		
		signal.start();
		
		Car c1=new Car("car A",signal);
		Car c2=new Car("car B",signal);
		Car c3=new Car("car c",signal);
		
		c1.start();
		c2.start();
		c3.start();

	}

}
