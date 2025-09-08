package com.pg.sports.reward.core.SOLIDprinciples.D;

public class LiskovSubstitutionPrincipleAndDependencyInversion {
	public static void main(String[] args) {
		Paymnt payment = new COD();
		PaymentCheckout checkout = new PaymentCheckout(payment);
		checkout.processOrder(100);
	}
}

interface Paymnt {
	void pay();
}

interface OnlinePayment extends Paymnt {
}

class PayTM implements OnlinePayment {
	@Override
	public void pay() {
		System.out.println("Paid via UPI");
	}
}

class COD implements Paymnt {
	public void pay() {
		System.out.println("Paid via cod");
	}
}

class PaymentCheckout {
	
	private Paymnt payment;
	
	PaymentCheckout( Paymnt   payment){
		  this.payment =   payment;
	}
	
	void processOrder(double d) {
		payment.pay();
	}
	
}