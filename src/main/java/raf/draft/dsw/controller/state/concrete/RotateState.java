package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.event.MouseEvent;

public class RotateState implements State {
    private Room room;
    private CustomJPanel panel;

    @Override
    public void handleClick(RoomView roomView, MouseEvent e) {
        panel = (CustomJPanel) MainFrame.getInstance().getTabovi().getSelectedComponent();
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
