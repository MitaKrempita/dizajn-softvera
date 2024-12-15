package raf.draft.dsw.gui.swing;

import raf.draft.dsw.controller.actions.ActionManager;

import javax.swing.*;


public class StateBar extends JToolBar {
    public StateBar(ActionManager am) {
        super(VERTICAL);
        setFloatable(false);

        add(am.getAddAction());
        add(am.getSelectAction());
        add(am.getMoveAction());
        add(am.getEditElementAction());
        add(am.getResizeAction());
        add(am.getRotateRightAction());
        add(am.getRotateLeftAction());
        add(am.getCopyAction());
        add(am.getPasteAction());
        add(am.getDeleteAction());
    }
}
