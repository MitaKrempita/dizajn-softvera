package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.AbstractCommand;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class RotateLeftCommand extends AbstractCommand {
    private RoomElement roomElement;

    public RotateLeftCommand(RoomElement roomElement) {
        this.roomElement = roomElement;
    }

    @Override
    public void doCommand() {
        roomElement.setRotation(roomElement.getRotation() - (90.0 * (Math.PI /180)));
//        roomElement.setRotation(roomElement.getRotation() - (90* (Math.PI / 180)));
//        double radiants = Math.toRadians(roomElement.getRotation());
//        //System.out.println(roomElement.getRectangle());
//        roomElement.setLocation(new Point(
//                (int) (roomElement.getLocation().x*Math.cos(radiants)-roomElement.getLocation().y*Math.sin(radiants)),
//                (int) ((roomElement.getLocation().x*Math.sin(radiants))-roomElement.getLocation().y*Math.cos(radiants))));
//        roomElement.setDimension(new Dimension(roomElement.getDimension().height,roomElement.getDimension().width));
//        roomElement.refreshRectangle();
    }

    @Override
    public void undoCommand() {
        roomElement.setRotation(roomElement.getRotation() + (90.0 * (Math.PI /180)));
    }
}
