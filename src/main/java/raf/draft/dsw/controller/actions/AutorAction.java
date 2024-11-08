package raf.draft.dsw.controller.actions;

import com.sun.tools.javac.Main;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

    public class AutorAction extends AbstractRoomAction {
        public AutorAction() {
            putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
            putValue(SMALL_ICON, loadIcon("/images/author.png"));
            putValue(NAME, "Autor Name");
            putValue(SHORT_DESCRIPTION, "Autor Name");
        }
        @Override
        public void actionPerformed(ActionEvent e) {
            String autorIme = JOptionPane.showInputDialog(null, "Unesite ime autora:");

            if (autorIme != null && !autorIme.trim().isEmpty() && ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null)) {
                DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
                Project project = (Project) selected.getDraftNode();
                    project.setAuthor(autorIme);
                MainFrame.getInstance().OsvezavanjeLabela(selected);

                MainFrame.getInstance().update("Ime Autora je promenjeno!");

                }
            }

    }