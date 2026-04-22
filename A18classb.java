package com.javaintro;

public class A18classb {

// overriding the finalize() method 
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
		
		A18classb a1 = new A18classb();//--> object1
		System.out.println(a1); // --> Address of the object1
		
		A18classb a2 = new A18classb();//--> object2
		System.out.println(a2); // --> Address of the object2
		
		A18classb a3 = new A18classb();//--> object3
		System.out.println(a3); // --> Address of the object3
		
		// 1. nullifying the object reference
		a1= null;
		 
		A18classb a4 = new A18classb();//--> object4
		// 2. By re-assigning the object
		/* a1= a4; */
		
		//3. Anonymous object
		new A18classb();
		
		// below system.gc() --> runs the Garbage Collector in the Java Virtual Machine. This GC calls the finalize method if we have any nullified objects.
		System.gc(); 
		
		
	// here after assigning a1 as null(nullifying object), the memory address will be deleted (Garbage collector)
		System.out.println("after value of a1:"+a1); 
		System.out.println("after value of a2:"+a2);
		System.out.println("after value of a3:"+a3);
		
		System.out.println("after value of a4:"+a4); //here observe the o/p as address is moving after nullifying. 
	}
}
