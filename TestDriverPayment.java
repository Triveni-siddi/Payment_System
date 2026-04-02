package com.oops.paymentsystem;

import java.util.Scanner;

public class TestDriverPayment {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ShoppingCart cart = new ShoppingCart();
		System.out.println("Enter the amount to pay");
		double amount = sc.nextDouble();
		sc.nextLine();
		System.out.println("Choose the payment method : ");
		System.out.println("1. Using Credit card ");
		System.out.println("2. Using UPI ");
		System.out.println("3. Using PayPal");
		int choice = sc.nextInt();
		sc.nextLine();

		switch (choice) {
		case 1:
			System.out.println("Enter Credit card Number : ");
			String cardNumber = sc.nextLine();
			cart.setPayment(new CreditCard(cardNumber));
			break;

		case 2:
			System.out.println("Enter UPI Number : ");
			String upiId = sc.nextLine();
			cart.setPayment(new Upi(upiId));
			break;
		case 3:
			System.out.println("Enter Email ID : ");
			String emailId = sc.nextLine();
			cart.setPayment(new PayPal(emailId));
			break;

		default:
			System.out.println("Invalid choice !!! ");
		}

		cart.display(amount);

		sc.close();
	}

}
