package raf.draft.dsw.gui.swing;

import raf.draft.dsw.controller.actions.ActionManager;

import javax.swing.*;
import java.awt.event.KeyEvent;

public class MyMenuBar extends JMenuBar {
    public MyMenuBar(ActionManager am){
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        fileMenu.add(am.getNewProjectAction());
        fileMenu.add(am.getNewBuildingAction());
        fileMenu.add(am.getNewRoomAction());
        fileMenu.add(am.getNewProjectRemoveAction());
        fileMenu.add(am.getSaveAction());
        fileMenu.add(am.getSaveAsAction());
        fileMenu.add(am.getProjectPathAction());
        fileMenu.add(am.getRenameAction());
        fileMenu.add(am.getAutorAction());
        fileMenu.add(am.getUndoAction());
        fileMenu.add(am.getRedoAction());
        fileMenu.add(am.getAboutUsAction());
        fileMenu.add(am.getExitAction());
        fileMenu.add(am.getAutorAction());
        fileMenu.add(am.getRenameAction());
        fileMenu.add(am.getProjectPathAction());
        fileMenu.add(am.getOrganizeAction());
        add(fileMenu);
    }
}
