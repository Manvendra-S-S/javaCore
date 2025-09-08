package com.pg.sports.reward.designPattern.behavioral;

public class EmailSubscriber implements Subscriber {
    private String email;

    public EmailSubscriber(String email) {
        this.email = email;
    }

    @Override
    public void update(String message) {
        System.out.println("Email subscriber (" + email + ") received the newsletter: " + message);
    }
}