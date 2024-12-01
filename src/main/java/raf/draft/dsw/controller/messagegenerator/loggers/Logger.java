package raf.draft.dsw.controller.messagegenerator.loggers;

import raf.draft.dsw.controller.observer.ISubscriber;

public interface Logger extends ISubscriber {

    @Override
    void updateSubscriber(String subscriberMessage);

    enum LoggerType{
        CONSOLE,
        FILE
    }
}
