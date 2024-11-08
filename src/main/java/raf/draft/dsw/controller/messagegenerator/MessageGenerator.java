package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.model.messages.ErrorCode;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.controller.messagegenerator.LoggerFactory;

@Getter
@Setter

public class MessageGenerator implements IPublisher {

    private final List<ISubscriber> subscribers;

    private MainFrame mainFrame = MainFrame.getInstance();

    private LoggerFactory loggerFactory;
    private ConsoleLogger consoleLogger;
    private FileLogger fileLogger;

    public MessageGenerator(LoggerFactory loggerFactory) {
        this.subscribers = new ArrayList<ISubscriber>();

        this.loggerFactory = loggerFactory;
        this.consoleLogger = (ConsoleLogger) loggerFactory.createLogger("console");
        this.fileLogger = (FileLogger) loggerFactory.createLogger("file");

        subscribers.add(consoleLogger);
        subscribers.add(fileLogger);
        subscribers.add(mainFrame);

    }

    public void generateMessage(ErrorCode errorCode) {
        ErrorMessageChecker errorMessageChecker = new ErrorMessageChecker();
        String messageText = errorMessageChecker.checkErrorCode(errorCode);

        Message message = new Message(messageText, Message.MessageType.ERROR);
        notifySubscribers(message.toString());
    }


    public void generateMessage(String messageText, Message.MessageType messageType) {
        Message message;
        if(messageType.equals(Message.MessageType.WARNING)) {
            message = new Message(messageText, Message.MessageType.WARNING);
        }
        else{
            message = new Message(messageText, Message.MessageType.INFO);
        }
        mainFrame.update(message.toString());
    }

    @Override
    public void addSubscriber(ISubscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(ISubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(String subscriberMessage) {
        //TODO ae ovo namesti da radi <3
        System.out.println("Pozvan notifySubscribers sa porukom: " + subscriberMessage);
        for (ISubscriber subscriber : subscribers) {
            subscriber.update(subscriberMessage);
        }
    }


}
