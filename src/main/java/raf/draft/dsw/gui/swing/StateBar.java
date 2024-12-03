package raf.draft.dsw.gui.swing;

import raf.draft.dsw.controller.actions.ActionManager;

import javax.swing.*;


public class StateBar extends JToolBar {
    public StateBar(ActionManager am) {
        super(VERTICAL);
        setFloatable(false);

        add(am.getAddAction());
        add(am.getCopyAction());
        add(am.getDeleteAction());
        add(am.getEditElementAction());
        add(am.getEditRoomAction());
        add(am.getMoveAction());
        add(am.getPasteAction());
        add(am.getResizeAction());
        add(am.getRotateAction());
        add(am.getSelectAction());
        add(am.getZoomAction());
    }
}
