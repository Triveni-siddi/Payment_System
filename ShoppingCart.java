package com.oops.paymentsystem;

public class ShoppingCart {
	private Payment payment;

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public void display(double amount) {
		
		if(payment==null) {
			System.out.println("No payment Method Selected. Select any Payment Method");
		}else {
		payment.pay(amount);
		}
	}

}
