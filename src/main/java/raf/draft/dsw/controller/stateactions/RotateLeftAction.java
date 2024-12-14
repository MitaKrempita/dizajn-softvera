package raf.draft.dsw.controller.stateactions;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RotateLeftAction extends AbstractStateAction{
    public RotateLeftAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_W, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/rotateLeft.png"));
        putValue(NAME, "Rotate Left");
        putValue(SHORT_DESCRIPTION, "Rotate Left");
    }

    private Room room;
    private CustomJPanel panel;

    @Override
    public void actionPerformed(ActionEvent e) {
        panel = (CustomJPanel) MainFrame.getInstance().getTabovi().getSelectedComponent();
        room = panel.getRoom();
        for(RoomElement roomElement: room.getFurniture())
        {
            if(roomElement.isSelected())
            {
                roomElement.setRotation(roomElement.getRotation() - (90* (Math.PI / 180)));

            }
        }
    }

}
