package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.serialization.Serialization;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

public class SaveAction extends AbstractRoomAction {
    JFileChooser fileChooser;

    public SaveAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/rename.png"));
        putValue(NAME, "Rename Selected");
        putValue(SHORT_DESCRIPTION, "Rename Selected");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Serialization serialization = new Serialization();
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            if (selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.ROOM) {
                Room room = (Room) selected.getDraftNode();
                if(room.getFilePath() == null)
                {
                String currentPath = room.getFilePath();

                JFileChooser fileChooser = new JFileChooser(currentPath);
                fileChooser.setDialogTitle("Odaberite novu putanju projekta");
                fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                int result = fileChooser.showOpenDialog(MainFrame.getInstance());

                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedDirectory = fileChooser.getSelectedFile();
                    String newPath = selectedDirectory.getAbsolutePath();

                    room.setFilePath(newPath);
                    System.out.println(room.getFilePath());
                    serialization.serealizuj((Room) selected.getDraftNode());
                }
                }
                else serialization.serealizuj((Room) selected.getDraftNode());
            }
        }
    }
}
