package raf.draft.dsw.controller.messagegenerator;

import java.io.*;

public class FileLogger implements Logger{

    @Override
    public void update(String subscriberMessage) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("/log.txt",true))) {
            writer.write(subscriberMessage +'\n');
            System.out.println("upisano");
            writer.close();
        } catch (IOException e) {
            System.err.println("Greška tokom upisivanja u log.txt: " + e.getMessage());
        }
    }
}
