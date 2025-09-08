package com.pg.sports.reward.designPattern.behavioral;
import java.util.ArrayList;
import java.util.List;

public class NewsletterPublisher {
    private List<Subscriber> subscribers = new ArrayList<>();
    private String newsletter;

    // Method to subscribe an observer
    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    // Method to unsubscribe an observer
    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    // Notify all observers about the newsletter publication
    public void publishNewsletter(String newsletter) {
        this.newsletter = newsletter;
        notifySubscribers();
    }

    private void notifySubscribers() {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(newsletter);
        }
    }
}
