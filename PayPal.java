package com.oops.paymentsystem;

public class PayPal implements Payment {
	private String emailId;

	public PayPal(String emailId) {
		this.emailId= emailId;
	}

	public void setMailId(String emailId) {
		this.emailId = emailId;
	}

	@Override
	public void pay(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Credited amount  : " + amount  );
		System.out.println(". Using MailId : " + emailId);
	}

}
