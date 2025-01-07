package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.serialization.Serialization;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;

public class OpenAction extends AbstractRoomAction{
    JFileChooser fileChooser;
    Serialization serialization;
    public OpenAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK | ActionEvent.SHIFT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/open.png"));
        putValue(NAME, "Open");
        putValue(SHORT_DESCRIPTION, "Open Project");
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        Object[] options = {"Da", "Ne"};
        int option = JOptionPane.showOptionDialog(
                MainFrame.getInstance(),
                "Želite li da zamenite trenutnu sobu i otvorite novu iz fajla?",
                "Izbor opcije",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );
        if (option == 0) {
            DraftTreeItem selectedItem = MainFrame.getInstance().getDraftTree().getSelectedNode();
            Room currentRoom;
            if (selectedItem != null && selectedItem.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.ROOM) {

                currentRoom = (Room) selectedItem.getDraftNode();

                Iterator<RoomElement> iterator = currentRoom.getFurniture().iterator();
                while (iterator.hasNext()) {
                    RoomElement roomElement = iterator.next();
                    if(currentRoom.getFurniture().contains(roomElement)){
                        iterator.remove();
                        MainFrame.getInstance().getRoomView().getHashMap().entrySet().removeIf(entry -> entry.getValue() == roomElement);
                        currentRoom.getFurniture().remove(roomElement);
                        currentRoom.removeChild(roomElement);
                    }

                }
                MainFrame.getInstance().getRoomView().getTabovi().repaint();

            } else {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_MUST_BE_SELECTED);
                return;
            }

            serialization = new Serialization();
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
                loadFile(currentRoom, room, selectedFile);
            }

        }
    }

    private void loadFile(Room currentRoom, Room room, File selectedFile) {
        currentRoom.setFilePath(selectedFile.getAbsolutePath());
        serialization.updateRoom(currentRoom, room);
        currentRoom.setChanged(false);
        MainFrame.getInstance().getRoomView().getTabovi().repaint();
        MainFrame.getInstance().getDraftTree().updateTreeView();
    }
}
