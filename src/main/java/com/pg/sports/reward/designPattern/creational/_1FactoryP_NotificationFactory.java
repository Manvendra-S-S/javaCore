package com.pg.sports.reward.designPattern.creational;

public class _1FactoryP_NotificationFactory {
	
	public _1FactoryP_Notification getNotification(String notificationType)
	{
		switch(notificationType)
		{
			case "sms" :
				return new _1FactoryP_SMS();

			case "email" :
				return new _1FactoryP_Email();
			
				default:
					throw new IllegalArgumentException("Unknown notification type");
		}
	}
	public static void main(String[] args) {
		_1FactoryP_NotificationFactory factory = new _1FactoryP_NotificationFactory();
		_1FactoryP_Notification notification = factory.getNotification("sms");
		notification.notification();
	}
}
