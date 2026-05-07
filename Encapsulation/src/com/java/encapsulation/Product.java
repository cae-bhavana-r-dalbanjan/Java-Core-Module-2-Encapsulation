package com.java.encapsulation;

public class Product {
	
	private double price;

	public Product(double price) {
		super();
		this.price = price;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = this.price + price;
	}

}
