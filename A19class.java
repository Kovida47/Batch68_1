package com.javaintro;

public class A19class {
	
	// overriding the finalize() method 
		@Override
	protected void finalize() throws Throwable {
			System.out.println("finalize method called");
	}
	
	void hello() {
		System.out.println("Hello method");
		A19class a4= new A19class(); // object created inside a method.
	}
		
	public static void main(String[] args) {
		A19class a1= new A19class();
		A19class a2= new A19class();
		A19class a3= new A19class();
		//1. Nullify the objects
		a1=null;
		
		//2.Re-assigning the objects
		a2=a3;
		
		//3.Anonymous object
		new A19class();
		
		//4.object created inside a method
		//A19class a4 = new A19class(); // calling non-static method by creating object in static area
		//a4.hello(); // calling with object reference
		
		//Runs the Garbage collector in Java Virtual Machine
		System.gc();
		
		System.out.println("after value of a1:"+a1);
		System.out.println("after value of a2:"+a2);
		System.out.println("after value of a3:"+a3);
	}

}
