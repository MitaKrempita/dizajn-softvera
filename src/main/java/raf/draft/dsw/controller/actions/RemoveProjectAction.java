package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RemoveProjectAction extends AbstractRoomAction {
    public RemoveProjectAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_D, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/delete.png"));
        putValue(NAME, "Remove Project");
        putValue(SHORT_DESCRIPTION, "Remove Project");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        if (selected != null) {
            MainFrame.getInstance().getDraftTree().removeChild(selected);
        }
        if (selected.getDraftNode().getVrsta() == DraftNode.Vrsta.Soba) {
            String roomName = selected.getDraftNode().getIme();

            JTabbedPane tabbedPane = MainFrame.getInstance().getTabovi();
            for (int i = 0; i < tabbedPane.getTabCount(); i++) {
                if (tabbedPane.getTitleAt(i).equals(roomName)) {
                    tabbedPane.remove(i);
                    break;
                }
            }
        }
        ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().notifySubscribers("Obrisan node");
    }
}
