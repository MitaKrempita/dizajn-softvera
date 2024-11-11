package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.controller.messagegenerator.loggers.ConsoleLogger;
import raf.draft.dsw.controller.messagegenerator.loggers.FileLogger;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.model.messages.ErrorCode;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.controller.messagegenerator.loggers.LoggerFactory;
import raf.draft.dsw.model.messages.WarningCode;

@Getter
@Setter

public class MessageGenerator implements IPublisher {

    private final List<ISubscriber> subscribers;

    private MainFrame mainFrame = MainFrame.getInstance();

    private LoggerFactory loggerFactory;
    private ConsoleLogger consoleLogger;
    private FileLogger fileLogger;

    private ErrorCodeChecker errorCodeChecker;
    private WarningCodeChecker warningCodeChecker;

    public MessageGenerator(LoggerFactory loggerFactory) {
        this.subscribers = new ArrayList<ISubscriber>();

        this.loggerFactory = loggerFactory;
        this.consoleLogger = (ConsoleLogger) loggerFactory.createLogger("console");
        this.fileLogger = (FileLogger) loggerFactory.createLogger("file");

        subscribers.add(consoleLogger);
        subscribers.add(fileLogger);
        subscribers.add(mainFrame);

        this.errorCodeChecker = new ErrorCodeChecker();
        this.warningCodeChecker = new WarningCodeChecker();

    }

    public void generateMessage(ErrorCode errorCode) {
        String messageText = errorCodeChecker.checkErrorCode(errorCode);

        Message message = new Message(messageText, Message.MessageType.ERROR);
        notifySubscribers(message.toString());
    }
    public void generateMessage(ErrorCode errorCode, String extraDetails) {
        String messageText = errorCodeChecker.checkErrorCode(errorCode);

        Message message = new Message(messageText + " " + extraDetails, Message.MessageType.ERROR);
        notifySubscribers(message.toString());
    }

    public void generateMessage(WarningCode warningCode) {
        String messageText = warningCodeChecker.checkWarningCode(warningCode);

        Message message = new Message(messageText, Message.MessageType.WARNING);
        mainFrame.updateSubscribers(message.toString());
    }
    public void generateMessage(WarningCode warningCode,String extraDetails) {
        String messageText = warningCodeChecker.checkWarningCode(warningCode);

        Message message = new Message(messageText + " " + extraDetails, Message.MessageType.WARNING);
        mainFrame.updateSubscribers(message.toString());
    }


    public void generateMessage(String messageText) {
        Message message = new Message(messageText, Message.MessageType.INFO);
        mainFrame.updateSubscribers(message.toString());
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
        for (ISubscriber subscriber : subscribers) {
            subscriber.updateSubscribers(subscriberMessage);
        }
    }


}
