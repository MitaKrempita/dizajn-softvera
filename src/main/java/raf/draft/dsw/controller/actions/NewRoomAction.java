package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewRoomAction extends AbstractRoomAction{
    public NewRoomAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_R, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/novaSoba.png"));
        putValue(NAME, "New Room");
        putValue(SHORT_DESCRIPTION, "New Room");
    }

    public void actionPerformed(ActionEvent arg0) {
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            DraftNode.DraftNodeType selectedType = selected.getDraftNode().getDraftNodeType();
            if (selectedType == DraftNode.DraftNodeType.PROJECT || selectedType == DraftNode.DraftNodeType.BUILDING) {
                DraftNode room = MainFrame.getInstance().getDraftTree().addChild(selected, DraftNode.DraftNodeType.ROOM);
            }
            else{
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_CREATION_MUST_HAVE_SELECTED_PROJECT_OR_BUILDING);
            }
        }
        else
        {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_CREATION_MUST_HAVE_SELECTED_PROJECT_OR_BUILDING);
        }
    }
}


