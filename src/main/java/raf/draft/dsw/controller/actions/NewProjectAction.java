package raf.draft.dsw.controller.actions;

import raf.draft.dsw.controller.messagegenerator.LoggerFactory;
import raf.draft.dsw.controller.messagegenerator.MessageGenerator;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.ErrorCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import static javax.swing.Action.ACCELERATOR_KEY;

public class NewProjectAction extends AbstractRoomAction {
    public NewProjectAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/project.png"));
        putValue(NAME, "New Project");
        putValue(SHORT_DESCRIPTION, "Create a new Project");
    }

    public void actionPerformed(ActionEvent arg0) {

        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();

        try {
            if (selected.getParent() == null) {
                MainFrame.getInstance().getDraftTree().addChild(selected, DraftNode.DraftNodeType.PROJECT);
            } else {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.PROJECT_EXPLORER_UNSELECTED);
            }
        }
        catch (Exception e) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NODE_UNSELECTED);
        }
    }
}
