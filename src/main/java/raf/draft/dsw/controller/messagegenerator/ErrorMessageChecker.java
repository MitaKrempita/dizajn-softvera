package raf.draft.dsw.controller.messagegenerator;

import raf.draft.dsw.model.messages.ErrorCode;
import raf.draft.dsw.model.messages.Message;

public class ErrorMessageChecker {

    private String messageText;

    public ErrorMessageChecker() {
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
            case NODE_CANNOT_BE_MODIFIED:
                messageText = "Čvor ne može biti promenjen.";
                break;
            case NAME_CANNOT_BE_EMPTY:
                messageText = "Ime ne može biti prazno.";
                break;
            case NAME_CANNOT_BE_CHANGED:
                messageText = "Ime ne može biti promenjeno.";
                break;
            case NAME_CANNOT_BE_SAME_IN_SAME_PATH:
                messageText = "Ime ne može imati isti naziv kao već postojeći element.";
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
            case NODE_UNSELECTED:
                messageText = "Nijedan čvor nije selektovan.";
                break;
            default:
                messageText = "Nepoznata greška.";

        }
        return messageText;
    }
}
