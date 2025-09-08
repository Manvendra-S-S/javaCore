package com.pg.sports.reward.designPattern.creational;

public class _1FactoryP_SMS implements _1FactoryP_Notification{

	@Override
	public void notification() {
		System.out.println("Sending notification via sms");
	}

}
