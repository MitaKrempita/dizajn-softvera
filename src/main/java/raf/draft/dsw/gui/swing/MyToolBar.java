package raf.draft.dsw.gui.swing;

import raf.draft.dsw.controller.actions.ActionManager;

import javax.swing.*;

public class MyToolBar extends JToolBar {
    public MyToolBar(ActionManager am){
        super(HORIZONTAL);
        setFloatable(false);



        add(am.getNewProjectAction());
        add(am.getNewBuildingAction());
        add(am.getNewRoomAction());
        add(am.getNewProjectRemoveAction());
        add(am.getAutorAction());
        add(am.getRenameAction());
        add(am.getProjectPathAction());
        add(am.getSaveAction());
        add(am.getSaveAsAction());
        add(am.getOpenAction());
        add(am.getUndoAction());
        add(am.getRedoAction());
        add(am.getOrganizeAction());

        add(Box.createHorizontalGlue());
        add(am.getAboutUsAction());
        add(am.getExitAction());
    }
}
