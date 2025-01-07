    package raf.draft.dsw.controller.state.concrete;

    import raf.draft.dsw.controller.state.State;
    import raf.draft.dsw.core.ApplicationFramework;
    import raf.draft.dsw.gui.swing.MainFrame;
    import raf.draft.dsw.gui.swing.tree.RoomView;
    import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
    import raf.draft.dsw.model.messages.ErrorCode;
    import raf.draft.dsw.model.nodes.DraftNode;
    import raf.draft.dsw.model.serialization.Serialization;
    import raf.draft.dsw.model.structures.Room;

    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.MouseEvent;
    import java.awt.event.MouseWheelEvent;
    import java.io.File;
    import java.io.IOException;

    public class EditRoomState implements State {
        private JTabbedPane tabovi;
        private RoomView selectedTab;
        private int width, height;
        private JFileChooser fileChooser;

        @Override
        public void handleClick(MouseEvent e) {
            System.out.println("Uso u roomState");
            tabovi = MainFrame.getInstance().getTabovi();
            selectedTab = (RoomView) tabovi.getSelectedComponent();
            Object[] options = {"Novo", "Šablon"};
            int option = JOptionPane.showOptionDialog(
                    MainFrame.getInstance(),
                    "Želite li da napravite novu sobu i da otvorite šablon?",
                    "Izbor opcije",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );
            if (option == 0) {
                try {
                    width = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite širinu sobe"));
                    height = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite visinu sobe"));
                } catch (Exception ex) {
                    ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.ROOM_SIZE_INVALID);
                }
                selectedTab.setDimension(new Dimension(width, height));
                selectedTab.setNovajlija(false);
            } else if (option == 1) {
                otvoriIzFajla();
            }
        }

        private void otvoriIzFajla() {
            Serialization serialization = new Serialization();
            fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Odaberite šablon za otvaranje");
            File initialDirectory = new File("src/main/resources/templates");
            if (initialDirectory.exists() && initialDirectory.isDirectory()) {
                fileChooser.setCurrentDirectory(initialDirectory);
            }
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
            fileChooser.setAcceptAllFileFilterUsed(false);
            fileChooser.addChoosableFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("JSON Files", "json"));

            int result = fileChooser.showOpenDialog(MainFrame.getInstance());
            Room room;
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                try {
                    room = serialization.deserealizuj(selectedFile);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                DraftTreeItem selectedItem = MainFrame.getInstance().getDraftTree().getSelectedNode();

                if (selectedItem != null && selectedItem.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.ROOM) {
                    Room currentRoom = (Room) selectedItem.getDraftNode();
                    serialization.updateRoom(currentRoom, room);
                    currentRoom.setChanged(false);
                    MainFrame.getInstance().getRoomView().getTabovi().repaint();
                    MainFrame.getInstance().getDraftTree().updateTreeView();
                }
            }


        }

        @Override
        public void handleScroll(MouseWheelEvent e) {

        }
    }
