package org.example;

public class SlackNotifier implements Notifier{
    @Override
    public void send(String message) {
        System.out.print("Sending " + message + " using Slack");
    }
}
