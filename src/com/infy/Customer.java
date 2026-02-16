package com.infy;

public class Customer {
	public String CustomerId;
	public String CustomerName;
	public long ContactNumber;
	public String address;
	
	public void displayCustomerDetails() {
		System.out.println("Displaying Customer Details\n***********");
		System.out.println("Customer Id : "+CustomerId);
		System.out.println("Customer Name : "+CustomerName);
		System.out.println("Contact Number : "+ContactNumber);
		System.out.println("Address : "+address);
		System.out.println();
	}
	
	public String foodName;
	public String cuisine;
	public String foodType;
	public int quantityAvailable;
	public double unitPrice;
	
	public void dispalyFoodItem() {
		System.out.println("Displaying Food Items\n*************");
		System.out.println("Food Name : "+foodName);
		System.out.println("Cuisine : "+cuisine);
		System.out.println("Food Type : "+foodType);
		System.out.println("Quantity Available : "+quantityAvailable);
		System.out.println("Unit Price : "+unitPrice);
		System.out.println();
	}
	
	public void payBill(double totalPrice,double discountPercentage) {
		System.out.println("Calculating total Bill...........");
		double priceAfterDiscount = totalPrice*(1-(discountPercentage/100));
		System.out.println("Hi "+CustomerName+" ,your final amount bill is "+(int)(priceAfterDiscount*100)/100);
		System.out.println();
	}
}
