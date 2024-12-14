package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.RoomView;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class EditRoomState implements State {
    private JTabbedPane tabovi;
    private CustomJPanel selectedTab;

    @Override
    public void handleClick(MouseEvent e) {
        tabovi= MainFrame.getInstance().getTabovi();
        selectedTab = (CustomJPanel) tabovi.getSelectedComponent();
        selectedTab.setNovajlija(true);
    }


    @Override
    public void handleScroll(MouseWheelEvent e) {

    }
}
