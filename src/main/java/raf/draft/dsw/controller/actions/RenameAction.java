package raf.draft.dsw.controller.actions;

import com.sun.tools.javac.Main;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RenameAction extends AbstractRoomAction{
    public RenameAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/rename.png"));
        putValue(NAME, "Rename Selected");
        putValue(SHORT_DESCRIPTION, "Rename Selected");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            if (selected != null) {
                String staroIme = selected.getDraftNode().getName();
                String novoIme = JOptionPane.showInputDialog(null, "Unesite novo ime:", selected.getDraftNode().getName());
                if (novoIme != null && !novoIme.trim().isEmpty()) {
                    selected.setName(novoIme);
                    RenamingTab(staroIme,novoIme,selected);
                    ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().notifySubscribers("Rename: " + novoIme);

                }
            }
        }
    }
    public void RenamingTab(String staroIme, String novoIme,DraftTreeItem selected)
    {
        for (int i = 0; i < MainFrame.getInstance().getTabovi().getTabCount(); i++) {

            if (MainFrame.getInstance().getTabovi().getTitleAt(i).equals(staroIme)) {

                MainFrame.getInstance().getTabovi().setTitleAt(i, novoIme);

                MainFrame.getInstance().getTabovi().setComponentAt(i, new CustomJPanel((Building) selected.getDraftNode().getParent()));
                break;
            }
        }

    }
}
