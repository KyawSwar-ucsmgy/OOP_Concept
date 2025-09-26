package org.example;

import javax.management.NotificationFilter;

public class EmailNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.print("Sending " + message + " using Email");
    }
}
