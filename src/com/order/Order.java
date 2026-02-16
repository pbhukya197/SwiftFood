package com.order;

public class Order {
	public int orderId;
	public String orderedFoods;
	public double totalPrice;
	public String status;
	
	public double calculateTotalPrice(int unitPrice) {
		double serviceCharge = unitPrice*0.05;
		totalPrice = unitPrice+serviceCharge;
		return totalPrice;
	}
	
	public void displayOrder() {
		System.out.println("Your Order Details\n***********");
		System.out.println("Order Id: "+orderId);
		System.out.println("Ordered Food: "+orderedFoods);
		System.out.println("Status: "+status);
		System.out.println("Total Price: "+totalPrice);
		System.out.println();
	}
	

}
