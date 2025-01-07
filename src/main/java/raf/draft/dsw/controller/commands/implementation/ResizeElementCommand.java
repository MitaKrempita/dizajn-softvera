package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.AbstractCommand;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class ResizeElementCommand extends AbstractCommand {

    private RoomElement roomElement;
    private Dimension startDimension;
    private Dimension newDimension;

    public ResizeElementCommand(RoomElement roomElement, Dimension startDimension, Dimension newDimension) {
        this.roomElement = roomElement;
        this.startDimension = startDimension;
        this.newDimension = newDimension;
    }

    @Override
    public void doCommand() {
        roomElement.setDimension(newDimension);
    }

    @Override
    public void undoCommand() {
        roomElement.setDimension(startDimension);
    }
}
