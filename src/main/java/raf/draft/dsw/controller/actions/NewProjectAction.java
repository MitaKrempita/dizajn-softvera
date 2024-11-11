package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewProjectAction extends AbstractRoomAction {
    ProjectExplorer projectExplorer;

    public NewProjectAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/project.png"));
        putValue(NAME, "New Project");
        putValue(SHORT_DESCRIPTION, "New Project");
    }

    public void actionPerformed(ActionEvent arg0) {
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            if (selected.getParent() == null) {
                MainFrame.getInstance().getDraftTree().addChild(selected, DraftNode.DraftNodeType.PROJECT);
            }
            else{
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.PROJECT_CREATION_MUST_HAVE_SELECTED_PROJECT_EXPLORER);
            }


        }
        else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.PROJECT_CREATION_MUST_HAVE_SELECTED_PROJECT_EXPLORER);
        }
    }
}
