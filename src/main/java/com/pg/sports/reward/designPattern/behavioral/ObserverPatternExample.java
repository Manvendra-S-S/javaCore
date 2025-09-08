package com.pg.sports.reward.designPattern.behavioral;

public class ObserverPatternExample {
    public static void main(String[] args) {
        // Create the publisher (subject)
        NewsletterPublisher publisher = new NewsletterPublisher();

        // Create some subscribers (observers)
        Subscriber emailSubscriber = new EmailSubscriber("email@example.com");
        Subscriber smsSubscriber = new SMSSubscriber("123-456-7890");

        // Subscribe to the newsletter
        publisher.subscribe(emailSubscriber);
        publisher.subscribe(smsSubscriber);

        // Publish a new newsletter, notifying all subscribers
        publisher.publishNewsletter("New Newsletter: Observer Pattern in Java!");

        // Unsubscribe the SMS subscriber
        publisher.unsubscribe(smsSubscriber);

        // Publish another newsletter to see the effect of unsubscribe
        publisher.publishNewsletter("New Newsletter: Design Patterns in Java!");
    }
}

