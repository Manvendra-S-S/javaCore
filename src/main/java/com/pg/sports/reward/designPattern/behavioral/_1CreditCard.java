package com.pg.sports.reward.designPattern.behavioral;

public class _1CreditCard implements _1Payment {
	public void pay(double amount) {
		System.out.println(amount + " : Paid using credit card");
	}
}
