package raf.draft.dsw.controller.actions;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;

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

    @Override
    public void actionPerformed(ActionEvent e) {
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();

            if (selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.PROJECT) {
                Project project = (Project) selected.getDraftNode();
                String currentPath = project.getFilePath();

                JFileChooser fileChooser = new JFileChooser(currentPath);
                fileChooser.setDialogTitle("Odaberite novu putanju projekta");
                fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                int result = fileChooser.showOpenDialog(MainFrame.getInstance());

                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedDirectory = fileChooser.getSelectedFile();
                    String newPath = selectedDirectory.getAbsolutePath();

                    project.setFilePath(newPath);

                    MainFrame.getInstance().getProjectLabel().setText("Putanja Projekta: " + newPath);

                    JOptionPane.showMessageDialog(MainFrame.getInstance(),
                            "Putanja projekta je uspešno promenjena.", "Uspešno", JOptionPane.INFORMATION_MESSAGE);
                }

            } else {
                JOptionPane.showMessageDialog(MainFrame.getInstance(),
                        "Selektujte projekat da biste promenili putanju.", "Greška", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
