package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.model.messages.ErrorCode;

public class ErrorCodeChecker {

    private String messageText;

    public ErrorCodeChecker() {
        this.messageText = "";
    }


    //TODO Dodati jos errorcode  (.../model/messages/ErrorCode)

    public String checkErrorCode(ErrorCode errorCode) {
        switch (errorCode) {
            // if(instanceof ...   DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();

            // TODO Promeniti da se zapisu tacni elementi gde se desi greska (Node.name, cannot change from ... to ...)

            case NODE_CANNOT_BE_DELETED:
                messageText = "Čvor ne može biti obrisan.";
                break;
            case NODE_CANNOT_BE_EMPTY:
                messageText = "Čvor ne može biti prazan.";
                break;
            case NAME_CANNOT_BE_EMPTY:
                messageText = "Ime ne može biti prazno.";
                break;
            case NAME_CANNOT_BE_CHANGED:
                messageText = "Ime ne može biti promenjeno.";
                break;
            case NODE_CANNOT_HAVE_SAME_NAME_AND_PATH:
                messageText = "Ime ne može imati isti naziv kao već postojeći element na istoj putanji.";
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
            case FILE_SIZE_ERROR:
                messageText = "Greška u veličini fajla.";
                break;
            case UNKNOWN_TYPE:
                messageText = "Nepoznat tip.";
                break;

            case PROJECT_EXPLORER_UNSELECTED:
                messageText = "Project Explorer mora biti selektovan.";
                break;
            case PROJECT_UNSELECTED:
                messageText = "Projekat mora selektovan.";
                break;
            case BUILDING_UNSELECTED:
                messageText = "Zgrada mora biti selektovana.";
                break;
//            case NODE_UNSELECTED:
//                messageText = "Nijedan čvor nije selektovan.";
//                break;
            case MISSING_IMAGE:
                messageText = "Slika nije nadjena.";
                break;
            default:
                messageText = "Nepoznata greška.";

        }
        return messageText;
    }
}
