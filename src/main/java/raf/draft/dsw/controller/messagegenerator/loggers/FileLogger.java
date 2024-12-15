package raf.draft.dsw.controller.messagegenerator.loggers;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileLogger implements Logger {

    @Override
    public void updateSubscriber(String subscriberMessage) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt",true))) {
            writer.write(subscriberMessage +'\n');
            writer.close();
        } catch (IOException e) {
            System.err.println("Greška tokom upisivanja u log.txt: " + e.getMessage());
        }
    }
}
