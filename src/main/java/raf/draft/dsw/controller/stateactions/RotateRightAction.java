package raf.draft.dsw.controller.stateactions;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RotateRightAction extends AbstractStateAction {
    public RotateRightAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_R, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/rotate.png"));
        putValue(NAME, "Rotate Right");
        putValue(SHORT_DESCRIPTION, "Rotate Right");
    }

    private Room room;
    private CustomJPanel panel;

    @Override
    public void actionPerformed(ActionEvent e) {
        Component selectedComponent = MainFrame.getInstance().getTabovi().getSelectedComponent();
        if (selectedComponent instanceof JScrollPane) {
            JScrollPane scrollPane = (JScrollPane) selectedComponent;
            panel = (CustomJPanel) scrollPane.getViewport().getView();
        } else if (selectedComponent instanceof CustomJPanel) {
            panel = (CustomJPanel) selectedComponent;
        } else {
            throw new IllegalStateException("Selected component is not a JScrollPane or CustomJPanel.");
        }
        room = panel.getRoom();
        for(RoomElement roomElement: room.getFurniture())
        {
            if(roomElement.isSelected())
            {
                roomElement.setRotation(roomElement.getRotation() + (90* (Math.PI / 180)));

            }
        }
    }

}
