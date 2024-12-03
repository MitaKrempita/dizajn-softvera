package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.controller.state.StateManager;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import java.awt.*;

public class ProjectView extends JPanel implements ISubscriber {
    private JLabel projectLabel;
    private JLabel objekatLabel;
    private JLabel autorLabel;

    private StateManager stateManager;

    public ProjectView(JLabel projectLabel, JLabel objekatLabel, JLabel autorLabel) {
        this.projectLabel = projectLabel;
        this.objekatLabel = objekatLabel;
        this.autorLabel = autorLabel;
        this.stateManager = new StateManager();
    }

    @Override
    public void updateSubscriber(String subscriberMessage) {
        if (subscriberMessage.contains("Update on")) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            if (selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.BUILDING) {
                projectLabel.setText("Projekat :" + selected.getDraftNode().getParent().getName());
                objekatLabel.setText("Objekat : " + selected.getDraftNode().getName());
            } else if (selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.ROOM) {

                if (selected.getDraftNode().getParent().getDraftNodeType() == DraftNode.DraftNodeType.BUILDING) {
                    objekatLabel.setText("Objekat : " + selected.getDraftNode().getParent().getName());
                    projectLabel.setText("Projekat :" + selected.getDraftNode().getParent().getParent().getName());
                } else {
                    projectLabel.setText("Projekat :" + selected.getDraftNode().getParent().getName());
                    objekatLabel.setText("Objekat : /");
                }
            } else if (selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.PROJECT) {
                projectLabel.setText("Projekat :" + selected.getDraftNode().getName());
                objekatLabel.setText("Objekat : /");
                Project project = (Project) selected.getDraftNode();
                if (project.getAuthor() != null)
                    autorLabel.setText("Autor: " + project.getAuthor());

            }
            if (selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.PROJECT_EXPLORER)
                autorLabel.setText("Autor: ");

        }
    }

    public State getCurrentState(){
        return stateManager.getCurrentState();
    }

    public void startAddState(){
        this.stateManager.setAddState();
    }
    public void startCopyState(){
        this.stateManager.setCopyState();
    }

    public void startPasteState(){
        this.stateManager.setPasteState();
    }

    public void startDeleteState(){
        this.stateManager.setDeleteState();
    }

    public void startEditElementState(){
        this.stateManager.setEditElementState();
    }

    public void startEditRoomState(){
        this.stateManager.setEditRoomState();
    }

    public void startMoveState(){
        this.stateManager.setMoveState();
    }

    public void startResizeState(){
        this.stateManager.setResizeState();
    }

    public void startRotateState(){
        this.stateManager.setRotateState();
    }

    public void startSelectState(){
        this.stateManager.setSelectState();
    }

    public void startZoomState(){
        this.stateManager.setZoomState();
    }


}




