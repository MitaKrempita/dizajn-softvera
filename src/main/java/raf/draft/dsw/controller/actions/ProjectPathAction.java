package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.ErrorCode;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.serialization.Serialization;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;

public class ProjectPathAction extends AbstractRoomAction {
    public ProjectPathAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_P, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/path.png"));
        putValue(NAME, "Change Project Path");
        putValue(SHORT_DESCRIPTION, "Change the project path");
    }
    Serialization serialization = new Serialization();
    @Override
    public void actionPerformed(ActionEvent e) {
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();

//            if (selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.PROJECT) {
//                Project project = (Project) selected.getDraftNode();
//                String currentPath = project.getFilePath();
//
//                JFileChooser fileChooser = new JFileChooser(currentPath);
//                fileChooser.setDialogTitle("Odaberite novu putanju projekta");
//                fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
//                int result = fileChooser.showOpenDialog(MainFrame.getInstance());
//
//                if (result == JFileChooser.APPROVE_OPTION) {
//                    File selectedDirectory = fileChooser.getSelectedFile();
//                    String newPath = selectedDirectory.getAbsolutePath();
//
//                    project.setFilePath(newPath);
//
//                    MainFrame.getInstance().getProjectLabel().setText("Putanja Projekta: " + newPath);
//
//                    ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Putanja projekta je uspešno promenjena.");
//                }
//            }
//            else{
//                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NODE_CANNOT_BE_MOVED, selected.getDraftNode().getName());
//            }
            serialization.serealizuj((Room) selected.getDraftNode());
        }
        else {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.NODE_MUST_BE_SELECTED);
        }
    }
}
