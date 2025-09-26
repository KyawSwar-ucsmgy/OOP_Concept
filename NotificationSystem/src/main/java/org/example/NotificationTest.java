package org.example;

import javax.management.Notification;
import javax.management.NotificationFilter;

public class NotificationTest {

    public static void  main(String[] args) {

        String message = "Hello OOP";

        //Send to selected media
        NotificationService media = new NotificationService(new FacebookNotifier(), new SMSNotifier(), new EmailNotifier(), new SlackNotifier());
        media.sendNotification(message);
    }
}
