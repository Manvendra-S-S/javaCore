package com.pg.sports.reward.designPattern.behavioral;

public class _1PaymentContext {

	private _1Payment payment;

	public _1PaymentContext(_1Payment paymentStrategy) {
		this.payment = paymentStrategy;
	}

	public void makePayment(Double d) {
		payment.pay(d);
	}
}
