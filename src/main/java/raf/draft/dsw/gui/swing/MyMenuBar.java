package raf.draft.dsw.gui.swing;

import raf.draft.dsw.controller.AboutUsAction;
import raf.draft.dsw.controller.ActionManager;
import raf.draft.dsw.controller.ExitAction;

import javax.swing.*;
import java.awt.event.KeyEvent;

public class MyMenuBar extends JMenuBar {
    public MyMenuBar(ActionManager actionManager){
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        ExitAction ea = (ExitAction) new ActionManager().getExitAction();
        AboutUsAction aua = (AboutUsAction) new ActionManager().getAboutUsAction();
        fileMenu.add(ea);
        fileMenu.add(aua);
        add(fileMenu);
    }
}
