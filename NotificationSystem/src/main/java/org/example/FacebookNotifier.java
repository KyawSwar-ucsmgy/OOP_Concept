package org.example;

public class FacebookNotifier implements Notifier{

    @Override
    public void send(String message) {
        System.out.print("Sending " + message + " using Facebook");
    }
}
