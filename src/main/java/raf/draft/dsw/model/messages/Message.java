package raf.draft.dsw.model.messages;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Message {

    private String text;
    private String type;
    private LocalDateTime timestamp;
    private String stringTimestamp;

    public Message(String text, String type) {
        this.text = text;
        this.type = type.toUpperCase();
        this.timestamp = LocalDateTime.now();
        this.stringTimestamp = timestamp.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    @Override
    public String toString() {
        return "["+ type+ "] [" + stringTimestamp + "] " + text;
    }
}
