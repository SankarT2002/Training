package com.Training.Practice;


class Numbers{
	public void operation() {
		System.out.println("The operation is done");
	}
	public void add() {		
		System.out.println("sum: "+(a+b+c));
	}
	public void sub() {
		System.out.println("Sub: "+(c-a+b));
	}

	int a=10;
	int b=20;
	int c=30;
}
class Add extends Numbers{
//	public void add() {		
//		System.out.println("sum: "+(a+b+c));
//	}
}
class Subract extends Numbers{
	public void sub() {
		System.out.println("Sub: "+(c-a+b));
	}
}
public class Inheritance {

	public static void main(String[] args) {
		Numbers num=new Numbers();
		Add a=new Add();
		Subract s=new Subract();
		
		s.sub();
		s.operation();
		a.add();
		a.operation();
	}
}
