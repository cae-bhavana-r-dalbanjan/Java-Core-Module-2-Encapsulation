package com.java.encapsulation;

public class JavaApp {
	
	public static void execution()
	{
		Product p1 = new Product(20);
		System.out.println(p1.getPrice());
		p1.setPrice(10);
		System.out.println(p1.getPrice());
	}

}
