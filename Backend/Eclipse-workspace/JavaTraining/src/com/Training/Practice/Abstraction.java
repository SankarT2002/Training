package com.Training.Practice;
 abstract class AbstractClass{
	
	public abstract void name();
	
	public void test() {
		System.out.println("Hellooo!!!");
	}
}

class Child extends AbstractClass{

	@Override
	//private,final,static cannot be abstracted because it does not allow method overriding
	public void name() {
		System.out.println("Abstaction!!!!!");
		
	}
	
}


public class Abstraction {
	//using abstract keyword

	public static void main(String[] args) {
		
		AbstractClass a=new Child();
		//object cannot be created for abstracted class 
		a.name();
		a.test();
	}

}
