package raf.draft.dsw.controller.commands;

import raf.draft.dsw.gui.swing.MainFrame;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class CommandManager {

    private List<AbstractCommand> commands = new ArrayList<AbstractCommand>();
    private static int currentCommandIndex = 0;

    public void addCommand(AbstractCommand command) {
        while(currentCommandIndex < commands.size()) {
            commands.remove(currentCommandIndex);
        }
        commands.add(command);
        doCommand();
    }


    public void doCommand(){
        System.out.println(currentCommandIndex);
        if(currentCommandIndex < commands.size()){
            commands.get(currentCommandIndex++).doCommand();
            //MainFrame.getInstance().getDraftTree().updateTreeView();
            MainFrame.getInstance().enableUndoAction();
            System.out.println(currentCommandIndex);
        }
        if(currentCommandIndex==commands.size()){
            MainFrame.getInstance().disableRedoAction();
        }
    }

    public void undoCommand(){
        System.out.println(currentCommandIndex);
        if(currentCommandIndex > 0){
            MainFrame.getInstance().enableRedoAction();
            commands.get(--currentCommandIndex).undoCommand();
            System.out.println(currentCommandIndex);
            //MainFrame.getInstance().getDraftTree().updateTreeView();
        }
        if(currentCommandIndex==0){
            MainFrame.getInstance().disableUndoAction();
        }
    }
}
