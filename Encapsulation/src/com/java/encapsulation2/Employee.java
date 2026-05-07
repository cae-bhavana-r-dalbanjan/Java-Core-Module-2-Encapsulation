package com.java.encapsulation2;

public class Employee {
	
	private double salary;

	public Employee(double salary) {
		super();
		this.salary = salary;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		if(salary > 0)
		{
		  this.salary = salary;
		}
		else
		{
			System.out.println("Inavalid salary");
		}
	}
	
	

}
