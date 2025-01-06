package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.AbstractCommand;
import raf.draft.dsw.model.structures.RoomElement;

public class RotateRightCommand extends AbstractCommand {
    private RoomElement roomElement;

    public RotateRightCommand(RoomElement roomElement) {
        this.roomElement = roomElement;
    }

    @Override
    public void doCommand() {

        roomElement.setRotation(roomElement.getRotation() + (90* (Math.PI / 180)));
    }

    @Override
    public void undoCommand() {
        roomElement.setRotation(roomElement.getRotation() - (90* (Math.PI / 180)));
    }
}
