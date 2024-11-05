package raf.draft.dsw.controller.messagegenerator;

public class LoggerFactory {
    public  Logger createLogger(Logger.LoggerType loggerType) {
        if(loggerType.equals(Logger.LoggerType.CONSOLE)){
            return new ConsoleLogger();
        }
        else if(loggerType.equals(Logger.LoggerType.FILE)){
            return new FileLogger();
        }
        else {
            throw new IllegalArgumentException("Pogresan tip za loggerFactory: " + loggerType);
        }

    }



}
