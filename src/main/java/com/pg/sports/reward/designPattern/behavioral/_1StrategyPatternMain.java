package com.pg.sports.reward.designPattern.behavioral;

public class _1StrategyPatternMain {
	public static void main(String[] args) {
		_1CreditCard card = new _1CreditCard();
		_1Upi upi = new _1Upi();
		_1PaymentContext strategyone = new _1PaymentContext(card);
		strategyone.makePayment(100d);
		_1PaymentContext  strategytwo = new _1PaymentContext(upi);
		strategytwo.makePayment(150d);
		
	}
}
