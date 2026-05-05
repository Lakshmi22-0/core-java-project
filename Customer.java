package com.javaintroduction;

public class Customer {
 protected void finalize() {
	 System.out.println("Finalise method called");
 }
	public static void main(String[] args) {
		Customer c = new Customer();
		Customer c1 = new Customer();
		Customer c2 = new Customer();
		Customer c3 = new Customer();
		c=c1;
		c1=null;
	    c2=null;
		System.out.println("c : " + c);
		System.out.println("c1 : " + c1);
		System.out.println("c2 : " + c2);
		System.out.println("c3 : " + c3);
		
		System.out.println("Ended");

	}

}
//reassign
