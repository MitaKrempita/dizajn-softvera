package raf.draft.dsw.controller.actions;

import com.sun.tools.javac.Main;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.ErrorCode;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class AutorAction extends AbstractRoomAction {
    public AutorAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_A, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/author.png"));
        putValue(NAME, "Autor Name");
        putValue(SHORT_DESCRIPTION, "Autor Name");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null)) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();

            if (selected.getDraftNode().getDraftNodeType().equals(DraftNode.DraftNodeType.PROJECT)) {
                String autorIme = JOptionPane.showInputDialog(null, "Unesite ime autora:");

                if (autorIme != null && !autorIme.trim().isEmpty()) {
                    Project project = (Project) selected.getDraftNode();
                    project.setAuthor(autorIme);
                    MainFrame.getInstance().OsvezavanjeLabela(selected);
                }
                else{
                    ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NAME_CANNOT_BE_EMPTY);
                }
            }
            else {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.AUTHOR_MUST_HAVE_SELECTED_PROJECT);
            }
        } else {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.NODE_MUST_BE_SELECTED);

        }
    }

}