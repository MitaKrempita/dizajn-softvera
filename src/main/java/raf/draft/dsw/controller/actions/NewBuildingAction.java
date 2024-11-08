package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.ErrorCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewBuildingAction extends AbstractRoomAction {
    public NewBuildingAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_B, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/dodajZgradu.png"));
        putValue(NAME, "New Building");
        putValue(SHORT_DESCRIPTION, "Create a new Building");
    }

    public void actionPerformed(ActionEvent arg0) {

        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        DraftNode.DraftNodeType selectedType = selected.getDraftNode().getDraftNodeType();

        try {
            if (selectedType.equals(DraftNode.DraftNodeType.PROJECT)) {
                MainFrame.getInstance().getDraftTree().addChild(selected, DraftNode.DraftNodeType.BUILDING);
            } else {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.PROJECT_UNSELECTED);
            }
        }
        catch (Exception e) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NODE_UNSELECTED);
        }

    }
}
