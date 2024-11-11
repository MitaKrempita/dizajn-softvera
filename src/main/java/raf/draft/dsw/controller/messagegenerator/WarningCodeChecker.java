package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.model.messages.WarningCode;

public class WarningCodeChecker {

    private String messageText;

    public WarningCodeChecker() {
        this.messageText = "";
    }

    public String checkWarningCode(WarningCode warningCode) {

        switch (warningCode) {
            case PROJECT_EXPLORER_CANT_BE_RENAMED:
                messageText = "Project Explorer ne može biti preimenovan.";
                break;
            case PROJECT_EXPLORER_CANT_BE_DELETED:
                messageText = "Project Explorer ne može biti izbrisan.";
                break;

            case PROJECT_CREATION_HAVE_SELECTED_PROJECT_EXPLORER:
                messageText = "Za pravljenje novog projekta, mora biti izabran Project Explorer.";
                break;
            case BUILDING_CREATION_HAVE_SELECTED_PROJECT:
                messageText = "Za pravljenje nove zgrade, mora biti izabran Projekat.";
                break;
            case ROOM_CREATION_HAVE_SELECTED_PROJECT_OR_BUILDING:
                messageText = "Za pravljenje nove sobe, mora biti izabran Projekat ili Zgrada.";
                break;

            case NODE_MUST_BE_SELECTED:
                messageText = "Mora biti izabran neki čvor.";
                break;


            default:
                messageText = "Nepoznato upozorenje.";
        }

        return messageText;
    }
}
