package com.pg.sports.reward.designPattern.creational;

public class _2BuilderPattern_Main {
	public static void main(String[] args) {
		_2BuilderPattern_User user = new _2BuilderPattern_User.Builder("Maan")
				.setLastName("Singh")
				.build();
		System.out.println(user.toString());
	}
}
