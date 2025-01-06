package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.AbstractCommand;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class MoveElementCommand extends AbstractCommand {

    private RoomElement element;
    private final Point startLocation;
    private Point newLocation;

    public MoveElementCommand(RoomElement element, Point startLocation, Point newLocation) {
        this.element = element;
        this.startLocation = startLocation;
        this.newLocation = newLocation;
    }

    @Override
    public void doCommand() {
        element.setLocation(newLocation);
        element.setStartLocation(element.getLocation());
    }

    @Override
    public void undoCommand() {
        element.setLocation(startLocation);
    }
}
