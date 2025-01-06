package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.AbstractCommand;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MoveElementCommand extends AbstractCommand {

    private RoomElement element;
    private Point oldLocation;
    private Point newLocation;

    public MoveElementCommand(RoomElement element, Point oldLocation, Point newLocation) {
        this.element = element;
        this.oldLocation = oldLocation;
        this.newLocation = newLocation;
    }

    @Override
    public void doCommand() {
        element.setLocation(newLocation);

    }

    @Override
    public void undoCommand() {
        element.setLocation(oldLocation);
    }
}
