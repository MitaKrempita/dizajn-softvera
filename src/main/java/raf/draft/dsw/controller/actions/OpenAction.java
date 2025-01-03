package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.serialization.Serialization;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

public class OpenAction extends AbstractRoomAction{
    JFileChooser fileChooser;
    public OpenAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK | ActionEvent.SHIFT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/rename.png"));
        putValue(NAME, "Rename Selected");
        putValue(SHORT_DESCRIPTION, "Rename Selected");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        Serialization serialization = new Serialization();
        Room room;
        fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Odaberite projekat za otvaranje");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setAcceptAllFileFilterUsed(false);
        fileChooser.addChoosableFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("JSON Files", "json"));

        int result = fileChooser.showOpenDialog(MainFrame.getInstance());

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try {
                 room = serialization.deserealizuj(selectedFile);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }

            Object[] options = {"This Room", "New Room"};
            int option = JOptionPane.showOptionDialog(
                    MainFrame.getInstance(),
                    "Želite li da zamenite trenutnu sobu ili kreirate novu sobu?",
                    "Izbor opcije",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (option == 0) {
                DraftTreeItem selectedItem = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();

                if (selectedItem != null && selectedItem.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.ROOM) {
                    Room currentRoom = (Room) selectedItem.getDraftNode();
                    currentRoom.setFilePath(selectedFile.getAbsolutePath());
                    serialization.updateRoom(currentRoom,room);
                    currentRoom.setChanged(false);

                    ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().notifySubscribers("Projekt otvoren: " + selectedFile.getName());
                }

            } else if (option == 1) {

            }
        }

    }
}
