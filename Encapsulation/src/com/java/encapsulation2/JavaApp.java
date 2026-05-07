package com.java.encapsulation2;

public class JavaApp {
	
	public static void execution()
	{
		Employee e1 = new Employee(5000);
		System.out.println(e1.getSalary());
		e1.setSalary(10000);
		System.out.println(e1.getSalary());
	}
	

}
