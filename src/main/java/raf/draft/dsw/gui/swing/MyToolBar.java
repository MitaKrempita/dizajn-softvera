package raf.draft.dsw.gui.swing;

import raf.draft.dsw.controller.actions.ActionManager;

import javax.swing.*;
import java.awt.event.KeyEvent;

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
        add(am.getNewRoomElementAction());

        add(Box.createHorizontalGlue());
        add(am.getAboutUsAction());
        add(am.getExitAction());
    }
}
