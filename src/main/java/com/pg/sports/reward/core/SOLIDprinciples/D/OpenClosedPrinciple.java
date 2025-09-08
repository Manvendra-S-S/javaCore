package com.pg.sports.reward.core.SOLIDprinciples.D;

public class OpenClosedPrinciple extends area{
	private double pi = 3.14;
	@Override
	void area() {
		System.out.println(pi*4*4);
	}

}

abstract class area{
	abstract void area();
}
