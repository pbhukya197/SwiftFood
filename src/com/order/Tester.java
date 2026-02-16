package com.order;

public class Tester {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Order order = new Order();
		order.orderId=102;
		order.orderedFoods="Chicken Kebab";
		order.status="Delivered";
		
		double finalPrice = order.calculateTotalPrice(220);
		
		order.displayOrder();
	}
}
