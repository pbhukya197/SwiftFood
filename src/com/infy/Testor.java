package com.infy;

public class Testor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Customer customer = new Customer();
		customer.CustomerId="101";
		customer.CustomerName="Bhukya Praveen";
		customer.ContactNumber=6352147896L;
		customer.address="New York,USA";
		customer.displayCustomerDetails();
		
		//FoodItem Details
		Customer fooditem = new Customer();
		fooditem.foodName="Chicken Biryani";
		fooditem.foodType="Non-Veg";
		fooditem.cuisine="XXXX";
		fooditem.quantityAvailable=2;
		fooditem.unitPrice=500.25D;
		fooditem.dispalyFoodItem();
		customer.payBill(500, 50);
	}

}
