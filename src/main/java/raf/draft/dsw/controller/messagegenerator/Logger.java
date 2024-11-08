package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.messages.Message;

public interface Logger extends ISubscriber {

    @Override
    void update(String subscriberMessage);

    enum LoggerType{
        CONSOLE,
        FILE
    }
}
