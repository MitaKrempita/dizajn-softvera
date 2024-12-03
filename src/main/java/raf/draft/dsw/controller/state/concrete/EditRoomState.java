package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.RoomView;

import javax.swing.*;
import java.awt.*;

public class EditRoomState implements State {
    @Override
    public void handleClick(RoomView roomView, Point point) {

        JTabbedPane tabovi = roomView.getTabovi();
        if (tabovi.getSelectedComponent() != null) {
            CustomJPanel selectedTab = (CustomJPanel) tabovi.getSelectedComponent();

            if (selectedTab.isNovajlija()) {

                int width = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite širinu"));
                int height = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite visinu"));

                selectedTab.setDimension(new Dimension(width, height));

                ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().notifySubscribers("Provera popunjenosti" + selectedTab);

                selectedTab.repaint();

            }
        }


    }
}
