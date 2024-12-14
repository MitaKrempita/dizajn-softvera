package raf.draft.dsw.controller.actions;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.ErrorCode;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RemoveProjectAction extends AbstractRoomAction {
    public RemoveProjectAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/delete.png"));
        putValue(NAME, "Remove Project");
        putValue(SHORT_DESCRIPTION, "Remove Project");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            DraftNode.DraftNodeType selectedType = selected.getDraftNode().getDraftNodeType();
            if(selectedType.equals(DraftNode.DraftNodeType.PROJECT_EXPLORER)) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NODE_CANNOT_BE_DELETED,selected.getDraftNode().getName());
            }
            if (selected != null) {
                MainFrame.getInstance().getDraftTree().removeChild(selected);
            }
            if (selectedType == DraftNode.DraftNodeType.ROOM) {
                String roomName = selected.getDraftNode().getName();

                JTabbedPane tabbedPane =  MainFrame.getInstance().getTabovi();
                for (int i = 0; i < tabbedPane.getTabCount(); i++) {
                    if (tabbedPane.getTitleAt(i).equals(roomName)) {
                        tabbedPane.remove(i);
                        break;
                    }
                }
            } else if (selectedType == DraftNode.DraftNodeType.BUILDING) {
                ObrisiTabove(selected);
            } else if (selectedType == DraftNode.DraftNodeType.PROJECT) {
                for (int i = 0; i < selected.getChildCount(); i++) {
                    ObrisiTabove(selected);
                }
            }
            ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().notifySubscribers("Obrisan node");
        }
    }

    private void ObrisiTabove (DraftTreeItem selected)
    {
        for (int i = 0; i < selected.getChildCount(); i++) {
            DraftTreeItem dete = (DraftTreeItem) selected.getChildAt(i);
            String imeDeteta = dete.getDraftNode().getName();

            JTabbedPane tabbedPane = MainFrame.getInstance().getTabovi();
            for (int j = 0; j < tabbedPane.getTabCount(); j++) {
                if (tabbedPane.getTitleAt(j).equals(imeDeteta)) {
                    tabbedPane.remove(j);
                    break;
                }
            }

            ObrisiTabove(dete);

        }
    }
}



