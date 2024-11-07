package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.MainFrame;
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

    public void generateMessage(String messageText, String type, String errorcode){
        if(type.equalsIgnoreCase("ERROR")){

            // TODO Dodati jos errorcode [enum?]
            switch(errorcode){

                // TODO Promeniti da se zapisu tacni elementi gde se desi greska (Node.ime, cannot change from ... to ...)
                case "NODE_CANNOT_BE_DELETED":
                    messageText = "(node.name) ne može biti obrisan.";
                    break;
                case "NAME_CANNOT_BE_EMPTY":
                    messageText = "Ime ne može biti prazno.";
                    break;
                case "FILE_NOT_FOUND":
                    messageText = "Fajl nije pronađen.";
                    break;
                default:
                    messageText = "Nepoznata greška.";

            }

            Message message = new Message(messageText, "ERROR");
            notifySubscribers(message.toString());
            return;
        }

        else if(type.equalsIgnoreCase("WARNING")){
            Message message = new Message(messageText, "WARNING");
            mainFrame.update(message.toString());
        }
        else if(type.equalsIgnoreCase("INFO")){
            Message message = new Message(messageText, "INFO");
            mainFrame.update(message.toString());
        }
        else {
            throw new IllegalArgumentException("Nepoznat tip poruke: " + type);
        }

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
