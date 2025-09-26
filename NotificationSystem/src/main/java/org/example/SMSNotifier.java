package org.example;

public class SMSNotifier implements Notifier{
    @Override
    public void send(String message) {
        System.out.print("Sending " + message + " using SMS");
    }
}
