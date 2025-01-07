package raf.draft.dsw.controller.commands.implementation;

import raf.draft.dsw.controller.commands.AbstractCommand;
import raf.draft.dsw.gui.swing.MainFrame;

public class CopyCommand extends AbstractCommand {
    @Override
    public void doCommand() {
        MainFrame.getInstance().getRoomView().copySelectedItems();
    }

    @Override
    public void undoCommand() {
        MainFrame.getInstance().getRoomView().clearCopiedItems();

    }
}
