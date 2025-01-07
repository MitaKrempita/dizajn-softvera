package raf.draft.dsw.controller.actions;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.serialization.Serialization;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;

public class SaveAsAction extends AbstractRoomAction{
    public SaveAsAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK | ActionEvent.SHIFT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/save as.png"));
        putValue(NAME, "Save as");
        putValue(SHORT_DESCRIPTION, "Save as");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        Serialization serialization = new Serialization();
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            if (selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.ROOM) {
                Room room = (Room) selected.getDraftNode();
                    String currentPath = room.getFilePath();
                    JFileChooser fileChooser = new JFileChooser(currentPath);
                    fileChooser.setDialogTitle("Odaberite novu putanju projekta");
                    fileChooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
                    int result = fileChooser.showOpenDialog(MainFrame.getInstance());

                    if (result == JFileChooser.APPROVE_OPTION) {
                        File selectedDirectory = fileChooser.getSelectedFile();
                        String newPath = selectedDirectory.getAbsolutePath();

                        room.setFilePath(newPath);
                        System.out.println(room.getFilePath());
                        serialization.serealizujSaNovimImenom((Room) selected.getDraftNode());
                    }
            }
        }
    }
}
