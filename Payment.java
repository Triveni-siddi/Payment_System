package com.oops.paymentsystem;

//Design a payment system in Java using interfaces.

//The system should support multiple payment methods like CreditCard
//, UPI, and PayPal.
//Each payment method should implement a common interface.
//The shopping cart should accept any payment method at runtime.
//Demonstrate switching strategies at runtime (i.e., changing payment 
//method without modifying the cart code).

public interface Payment {
	public void pay(double amount);
}
