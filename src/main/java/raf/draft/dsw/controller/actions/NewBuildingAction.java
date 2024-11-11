package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewBuildingAction extends AbstractRoomAction {
    public NewBuildingAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/dodajZgradu.png"));
        putValue(NAME, "New Building");
        putValue(SHORT_DESCRIPTION, "New Building");
    }

    public void actionPerformed(ActionEvent arg0) {
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            if (selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.PROJECT) {
                MainFrame.getInstance().getDraftTree().addChild(selected, DraftNode.DraftNodeType.BUILDING);
            }
            else{
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.BUILDING_CREATION_MUST_HAVE_SELECTED_PROJECT);
            }
        }
        else
        {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.BUILDING_CREATION_MUST_HAVE_SELECTED_PROJECT);
        }
    }
}
