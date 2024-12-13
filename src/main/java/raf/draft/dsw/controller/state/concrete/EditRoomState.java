package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.RoomView;

import javax.swing.*;
import java.awt.event.MouseEvent;

public class EditRoomState implements State {
    JTabbedPane tabovi;
    CustomJPanel selectedTab;

    @Override
    public void handleClick(RoomView roomView, MouseEvent e) {
        tabovi= MainFrame.getInstance().getTabovi();
        selectedTab = (CustomJPanel) tabovi.getSelectedComponent();
        selectedTab.setNovajlija(true);
    }
}
