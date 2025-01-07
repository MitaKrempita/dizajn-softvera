package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.model.messages.ErrorCode;

public class ErrorCodeChecker {

    private String messageText;

    public ErrorCodeChecker() {
        this.messageText = "";
    }

    public String checkErrorCode(ErrorCode errorCode) {
        switch (errorCode) {

            case NAME_CANNOT_BE_EMPTY:
                messageText = "Ime ne može biti prazno.";
                break;
            case NAME_CANNOT_BE_CHANGED:
                messageText = "Ime ne može biti promenjeno.";
                break;
            case NAME_CANNOT_BE_PROJECT_EXPLORER:
                messageText = "Ime ne može biti Project Explorer.";
                break;

            case NODE_CANNOT_BE_DELETED:
                messageText = "Čvor ne može biti obrisan.";
                break;
            case NODE_CANNOT_BE_EMPTY:
                messageText = "Čvor ne može biti prazan.";
                break;
            case NODE_CANNOT_HAVE_SAME_NAME_AND_PATH:
                messageText = "Ime ne može imati isti naziv kao već postojeći element na istoj putanji.";
                break;
            case NODE_CANNOT_BE_MOVED:
                messageText = "Čvoru se ne može promeniti putanja.";
                break;


            case FILE_NOT_FOUND:
                messageText = "Fajl nije pronađen.";
                break;
            case FILE_EMPTY:
                messageText = "Fajl je prazan.";
                break;
            case FILE_TYPE_UNKNOWN:
                messageText = "Nepoznat tip fajla.";
                break;
            case FILE_NAME_INVALID:
                messageText = "Ime fajla nije validno.";
                break;
            case FILE_PATH_MISSING:
                messageText = "Putanja fajla nije validna.";
                break;
            case ROOM_SIZE_INVALID:
                messageText = "Velicina sobe nije validna.";
                break;
            case UNKNOWN_TYPE:
                messageText = "Nepoznat tip.";
                break;

            case MISSING_IMAGE:
                messageText = "Slika nije nadjena.";
                break;

            default:
                messageText = "Nepoznata greška.";

        }
        return messageText;
    }
}
