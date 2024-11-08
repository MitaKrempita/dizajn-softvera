package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.ErrorCode;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RemoveProjectAction extends AbstractRoomAction {
    public RemoveProjectAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_D, ActionEvent.CTRL_MASK)); // Example shortcut
        putValue(SMALL_ICON, loadIcon("/images/delete.png"));
        putValue(NAME, "Remove Project");
        putValue(SHORT_DESCRIPTION, "Remove Project");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();

        try {
            if (selected.getParent() == null) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NODE_CANNOT_BE_DELETED);
            } else {
                MainFrame.getInstance().getDraftTree().removeChild(selected);
            }
        }
        catch (Exception ex) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NODE_UNSELECTED);
        }

    }
}
