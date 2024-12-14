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

    private ProjectView projectView;
    public RoomListener() {
        this.projectView = MainFrame.getInstance().getProjectView();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("mouseClicked");
        projectView.getCurrentState().handleClick(e);

    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        projectView.getCurrentState().handleScroll(e);
    }


}
