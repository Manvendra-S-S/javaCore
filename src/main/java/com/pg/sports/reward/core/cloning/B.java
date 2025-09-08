package com.pg.sports.reward.core.cloning;


public class B {
	String str;

	public B(String str) {
		this.str = str;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("B [str=");
		builder.append(str);
		builder.append("]");
		return builder.toString();
	}
}
