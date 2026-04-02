package com.oops.paymentsystem;

public class CreditCard implements Payment {
	private String cardNumber;
	
	public CreditCard(String cardNumber) {
		this.cardNumber=cardNumber;
	}

	public void setCardNum(String cardNumber) {
		this.cardNumber=cardNumber;
	}
	
	@Override
	public void pay(double amount) {
		// TODO Auto-generated method stub
		
		System.out.println("Credited amount : "+amount );
		System.out.println("Using CreditCard number :"+ cardNumber);
	}
	
}
