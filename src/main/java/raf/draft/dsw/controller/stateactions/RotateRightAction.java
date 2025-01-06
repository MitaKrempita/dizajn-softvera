package raf.draft.dsw.controller.stateactions;

import raf.draft.dsw.controller.commands.AbstractCommand;
import raf.draft.dsw.controller.commands.implementation.RotateLeftCommand;
import raf.draft.dsw.controller.commands.implementation.RotateRightCommand;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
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
    private RoomView panel;

    @Override
    public void actionPerformed(ActionEvent e) {
        panel = (RoomView) MainFrame.getInstance().getTabovi().getSelectedComponent();

        room = panel.getRoom();
        for(RoomElement roomElement: room.getFurniture())
        {
            if(roomElement.isSelected())
            {
                AbstractCommand rotateRightCommand = new RotateRightCommand(roomElement);
                ApplicationFramework.getInstance().getCommandManager().addCommand(rotateRightCommand);


//                roomElement.setRotation(roomElement.getRotation() + (90* (Math.PI / 180)));
//                double radiants = Math.toRadians(roomElement.getRotation());
//                System.out.println(roomElement.getRectangle());
//                roomElement.setLocation(new Point((int) (roomElement.getLocation().x*Math.cos(radiants)-roomElement.getLocation().y*Math.sin(radiants))
//                        ,  (int) ((roomElement.getLocation().x*Math.sin(radiants))-roomElement.getLocation().y*Math.cos(radiants))));
//                roomElement.setDimension(new Dimension(roomElement.getDimension().height,roomElement.getDimension().width));
//                roomElement.refreshRectangle();

            }
        }
    }

}
