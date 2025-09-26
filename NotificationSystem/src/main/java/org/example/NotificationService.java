package org.example;

public class NotificationService {

    private Notifier[] notifiers;
    public  NotificationService(Notifier... notifiers) {
        this.notifiers = notifiers;
    }

    public  void sendNotification(String message) {
        for (int i = 0; i < notifiers.length; i++) {
            notifiers[i].send(message);
            if (i < notifiers.length - 1) {
                System.out.print((","));
            }
        }
        System.out.println();
    }
}
