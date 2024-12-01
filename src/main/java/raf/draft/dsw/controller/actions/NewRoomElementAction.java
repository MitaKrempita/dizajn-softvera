package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewRoomElementAction extends AbstractRoomAction {

    public NewRoomElementAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/novaSoba.png"));
        putValue(NAME, "New Room");
        putValue(SHORT_DESCRIPTION, "New Room");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            DraftNode.DraftNodeType selectedType = selected.getDraftNode().getDraftNodeType();
            if (selectedType == DraftNode.DraftNodeType.ROOM) {
                DraftNode element = MainFrame.getInstance().getDraftTree().addChild(selected, DraftNode.DraftNodeType.ROOM_ELEMENT);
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
