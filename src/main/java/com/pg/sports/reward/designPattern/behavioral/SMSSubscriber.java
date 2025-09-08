package com.pg.sports.reward.designPattern.behavioral;

public class SMSSubscriber implements Subscriber {
    private String phoneNumber;

    public SMSSubscriber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(String message) {
        System.out.println("SMS subscriber (" + phoneNumber + ") received the newsletter: " + message);
    }
}