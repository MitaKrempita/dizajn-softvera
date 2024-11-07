package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.ErrorCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.Objects;

public class NewRoomAction extends AbstractRoomAction{
    public NewRoomAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/novaSoba.png"));
        putValue(NAME, "New Room");
        putValue(SHORT_DESCRIPTION, "New Room");
    }

    public void actionPerformed(ActionEvent arg0) {

        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        DraftNode.DraftNodeType selectedType = selected.getDraftNode().getDraftNodeType();

        try {
            if (selectedType.equals(DraftNode.DraftNodeType.BUILDING) || selectedType.equals(DraftNode.DraftNodeType.PROJECT)) {
                MainFrame.getInstance().getDraftTree().addChild(selected, DraftNode.DraftNodeType.ROOM);
            } else {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.BUILDING_UNSELECTED);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NODE_UNSELECTED);
        }

    }
}


