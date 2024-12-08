package raf.draft.dsw.controller.actions.stateactions;


import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.painter.Painter;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class DeleteAction extends AbstractStateAction {
    private boolean isDeleteStateActive = false;
    private CustomJPanel selectedTab;
    private Room room;

    public DeleteAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F1, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/delete.png"));
        putValue(NAME, "Delete");
        putValue(SHORT_DESCRIPTION, "Delete");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        selectedTab = (CustomJPanel) MainFrame.getInstance().getTabovi().getSelectedComponent();
        room = selectedTab.getRoom();
        int flag =0;
        for(RoomElement roomElement: room.getFurniture())
        {
            if(roomElement.isSelected())
                flag++;
        }
        if(flag == 0) {
            selectedTab.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent event) {
                    Iterator<RoomElement> iterator = selectedTab.getRoom().getFurniture().iterator();

                    while (iterator.hasNext()) {
                        RoomElement roomElement = iterator.next();

                        if (roomElement.getRectangle().contains(event.getPoint())) {
                            iterator.remove();
                            selectedTab.getHashMap().entrySet().removeIf(entry -> entry.getValue() == roomElement);
                            selectedTab.repaint();
                            selectedTab.getRoom().getFurniture().remove(roomElement);
                            selectedTab.getRoom().removeChild(roomElement);
                            break;
                        }
                    }
                }

            });
        }
        else {
            if (selectedTab != null) {
                Iterator<RoomElement> iterator = selectedTab.getRoom().getFurniture().iterator();

                while (iterator.hasNext()) {
                    RoomElement roomElement = iterator.next();
                    if (roomElement.isSelected()) {
                        iterator.remove();

                        selectedTab.getHashMap().entrySet().removeIf(entry -> entry.getValue() == roomElement);
                        selectedTab.getRoom().getFurniture().remove(roomElement);
                        selectedTab.getRoom().removeChild(roomElement);

                    }
                }

            }
        }
        selectedTab.repaint();

    }
}
