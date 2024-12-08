package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.controller.actions.AbstractRoomAction;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RotateAction  extends AbstractStateAction {
    private Room room;
    private CustomJPanel panel;
    public RotateAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F1, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/rotate.png"));
        putValue(NAME, "Rotate");
        putValue(SHORT_DESCRIPTION, "Rotate");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        panel = (CustomJPanel)MainFrame.getInstance().getTabovi().getSelectedComponent();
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
