package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.AbstractCommand;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class EditElementCommand extends AbstractCommand {
    private RoomElement roomElement;
    private Dimension oldDimension;
    private Dimension newDimension;

    public EditElementCommand(RoomElement roomElement, Dimension oldDimension, Dimension newDimension) {
        this.roomElement = roomElement;
        this.oldDimension = oldDimension;
        this.newDimension = newDimension;
    }

    @Override
    public void doCommand() {
        roomElement.setDimension(newDimension);
    }

    @Override
    public void undoCommand() {
        roomElement.setDimension(oldDimension);
    }
}
