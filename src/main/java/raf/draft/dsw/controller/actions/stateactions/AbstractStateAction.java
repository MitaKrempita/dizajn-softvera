package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.model.messages.ErrorCode;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL;

public abstract class AbstractStateAction extends AbstractAction {

    public Icon loadIcon(String path){
        Icon icon = null;
        URL ImageURL = getClass().getResource(path);
        if(ImageURL != null)
        {
            Image img = new ImageIcon(ImageURL).getImage();
            Image newImg = img.getScaledInstance(24, 24, Image.SCALE_DEFAULT);
            icon = new ImageIcon(newImg);
        }
        else
        {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.MISSING_IMAGE, "Path: "+ path);
        }
        return icon;
    }

}