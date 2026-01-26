package com.javaintro;

public class A18class {

	public static void main(String[] args) {
		System.out.println("main method started");
		// c1 is storing address of the object
/* A18class-->class name; a1 is variable; = -->equals to operator; 
   new --> is a keyword; A18class() --> constructor;
 */
		A18class a1 = new A18class();//--> memory
		
//com.javaintro.A18class@27716f4  --> this is hexa code which is 16 digits and takes 0-9 and a-f values 
		System.out.println(a1); // --> Address of the object

// for converting the hexacode to integer 
		int a = 0x27716f4; //  (0x)here assigning 0x27716f4 to a 
		System.out.println(a); // --> prints Hash code value -->41359092
	}

}
