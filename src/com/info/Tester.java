package com.info;

public class Tester {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Customer customer = new Customer();
		customer.setCustomerId(102);
		customer.setCustomerName("Praveen");
		customer.setContactNumber(9502036789L);
		customer.setAddress("New York,USA");
		
		System.out.println("Displaying Customer Details");
		// Displaying values of the instance variables using getter methods
		System.out.println("Customer Id : " + customer.getCustomerId());
		System.out.println("Customer Name : " + customer.getCustomerName());
		System.out.println("Contact Number : " + customer.getContactNumber());
		System.out.println("Address : " + customer.getAddress());

	}
	
	

}
