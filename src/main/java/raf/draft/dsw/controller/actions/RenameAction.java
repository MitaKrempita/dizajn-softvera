package raf.draft.dsw.controller.actions;

import com.sun.tools.javac.Main;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.ErrorCode;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RenameAction extends AbstractRoomAction {
    public RenameAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/rename.png"));
        putValue(NAME, "Rename Selected");
        putValue(SHORT_DESCRIPTION, "Rename Selected");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        if (selected != null) {
            if(selected.getParent() == null){
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NAME_CANNOT_BE_CHANGED,selected.getDraftNode().getName());
                return;
            }
            String staroIme = selected.getDraftNode().getName();
            String input = JOptionPane.showInputDialog(null, "Unesite novo ime:", selected.getDraftNode().getName());
            if(input == null){
                return;
            }
            String novoIme = input.trim();
            if(novoIme.equalsIgnoreCase("Project Explorer")){
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NAME_CANNOT_BE_PROJECT_EXPLORER);
                return;
            }
            if(novoIme.isBlank() || novoIme == null){
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NAME_CANNOT_BE_EMPTY);
                return;
            }
            if(postojiIme(novoIme,selected)){
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.NODE_CANNOT_HAVE_SAME_NAME_AND_PATH,novoIme);
                return;
            }
            if (novoIme != null && !novoIme.trim().isEmpty()) {
                selected.setName(novoIme);
                RenamingTab(staroIme, novoIme, selected);
            }
        } else {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.NODE_MUST_BE_SELECTED);
        }
    }
    private boolean postojiIme(String novoIme, DraftTreeItem selected){

        DraftTreeItem parent = (DraftTreeItem) selected.getParent();
        for(DraftTreeItem child : parent.getChildren()){
            if(child.getDraftNode().getName().equals(novoIme)){
                return true;
            }
        }

        return false;
    }

    private void RenamingTab(String staroIme, String novoIme, DraftTreeItem selected) {
        for (int i = 0; i < MainFrame.getInstance().getTabovi().getTabCount(); i++) {
            if (MainFrame.getInstance().getTabovi().getTitleAt(i).equals(staroIme)) {
                CustomJPanel currentPanel = (CustomJPanel) MainFrame.getInstance().getTabovi().getComponentAt(i);

                if (currentPanel != null) {
                    currentPanel.setName(novoIme);

                    currentPanel.updatePanelWithNewRoom(selected.getDraftNode(), (Building) selected.getDraftNode().getParent());

                    MainFrame.getInstance().getTabovi().setTitleAt(i, novoIme);

                    break;
                }
            }
        }
    }



}
