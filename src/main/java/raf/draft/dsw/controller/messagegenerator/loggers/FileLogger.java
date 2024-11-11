package raf.draft.dsw.controller.messagegenerator.loggers;

import java.io.*;

public class FileLogger implements Logger {

    @Override
    public void updateSubscribers(String subscriberMessage) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt",true))) {
            writer.write(subscriberMessage +'\n');
            writer.close();
        } catch (IOException e) {
            System.err.println("Greška tokom upisivanja u log.txt: " + e.getMessage());
        }
    }
}
