package raf.draft.dsw.controller.actions;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;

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
                String novoIme = JOptionPane.showInputDialog(null, "Unesite novo ime:", selected.getDraftNode().getName());
                if (novoIme != null && !novoIme.trim().isEmpty()) {
                    selected.setName(novoIme);
                    MainFrame.getInstance().update("Ime je uspešno promenjeno!");

                }
            }
        }
    }
}
