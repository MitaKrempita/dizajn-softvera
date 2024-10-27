package raf.draft.dsw.gui.swing;

import raf.draft.dsw.controller.AboutUsAction;
import raf.draft.dsw.controller.ActionManager;
import raf.draft.dsw.controller.ExitAction;

import javax.swing.*;

public class MyToolBar extends JToolBar {
    public MyToolBar(ActionManager am){
        super(HORIZONTAL);
        setFloatable(false);

        ExitAction ea = am.getExitAction();
        AboutUsAction aua = am.getAboutUsAction();

        add(am.getAboutUsAction());
        add(am.getExitAction());
    }
}
