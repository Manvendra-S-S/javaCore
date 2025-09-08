package com.pg.sports.reward.core.cloning;

public class A implements Cloneable {

	private int a ;
	private B b ;
	
	public A(int a, B b) {
		super();
		this.a = a;
		this.b = b;
	}

	
	
	public int getA() {
		return a;
	}



	public void setA(int a) {
		this.a = a;
	}



	public B getB() {
		return b;
	}



	public void setB(B b) {
		this.b = b;
	}



	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("A [a=");
		builder.append(a);
		builder.append(", b=");
		builder.append(b);
		builder.append("]");
		return builder.toString();
	}
	
}
