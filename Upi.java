package com.oops.paymentsystem;

public class Upi implements Payment {
	private String upiId;

	public Upi(String upiId) {
		this.upiId=upiId;
	}

	public void setUpi(String upiId) {
		this.upiId = upiId;
	}

	@Override
	public void pay(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Credited amount : " + amount );
		System.out.println("Using UPI ID: " + upiId);
	}

}
