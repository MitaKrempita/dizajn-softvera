package raf.draft.dsw.controller;

import com.sun.tools.javac.Main;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.ProjectView;
import raf.draft.dsw.gui.swing.tree.RoomView;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class RoomListener extends MouseAdapter {


    // TODO: fix inf loop/ program not starting
//    ProjectView projectView;
//    RoomView roomView;
//    public RoomListener() {
//        this.projectView = MainFrame.getInstance().getProjectView();
//        this.roomView = MainFrame.getInstance().getRoomView();
//    }

    @Override
    public void mouseClicked(MouseEvent e) {

        //projectView.getCurrentState().handleClick(roomView, e.getPoint());

    }

    @Override
    public void mouseDragged(MouseEvent e) {
        super.mouseDragged(e);
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        int rotation = e.getWheelRotation();

        super.mouseWheelMoved(e);
    }


}
