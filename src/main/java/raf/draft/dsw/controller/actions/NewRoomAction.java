package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class NewRoomAction extends AbstractRoomAction{
    public NewRoomAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/novaSoba.png"));
        putValue(NAME, "New Room");
        putValue(SHORT_DESCRIPTION, "New Room");
    }

    public void actionPerformed(ActionEvent arg0) {
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            if (selected.getDraftNode().vrsta == DraftNode.Vrsta.Projekat || selected.getDraftNode().vrsta == DraftNode.Vrsta.Zgrada) {
                DraftNode room = MainFrame.getInstance().getDraftTree().addChild(selected, DraftNode.Vrsta.Soba);
                room.setImeAutora(selected.getDraftNode().getImeAutora());

            }
            ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().notifySubscribers("Napravljena soba");
        }
    }
}


