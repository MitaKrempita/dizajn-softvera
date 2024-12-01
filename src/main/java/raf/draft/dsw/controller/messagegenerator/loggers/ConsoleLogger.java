package raf.draft.dsw.controller.messagegenerator.loggers;

public class ConsoleLogger implements Logger {

    @Override
    public void updateSubscriber(String subscriberMessage) {
        System.out.println(subscriberMessage);
    }
}
