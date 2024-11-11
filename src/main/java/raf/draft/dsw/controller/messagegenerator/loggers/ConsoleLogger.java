package raf.draft.dsw.controller.messagegenerator.loggers;

public class ConsoleLogger implements Logger {

    @Override
    public void updateSubscribers(String subscriberMessage) {
        System.out.println(subscriberMessage);
    }
}
