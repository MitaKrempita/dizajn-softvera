package raf.draft.dsw.controller.messagegenerator.loggers;

public class LoggerFactory {
    public Logger createLogger(String type) {
        if(type.equalsIgnoreCase("console")){
            return new ConsoleLogger();
        }
        else if(type.equalsIgnoreCase("file")){
            return new FileLogger();
        }
        else {
            throw new IllegalArgumentException("Pogresan tip za loggerFactory: " + type);
        }

    }



}
