package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.RoomView;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class ZoomState implements State {
    @Override
    public void handleClick(RoomView roomView, MouseEvent e) {

    }

    private float zoomFactor = 1.0f;
    private final float MIN_ZOOM = 0.5f;
    private final float MAX_ZOOM = 2.0f;

    @Override
    public void handleClick(RoomView roomView, MouseWheelEvent e) {

        int notches = e.getWheelRotation();

        if (notches < 0) {
            zoomFactor *= 1.1f;
        } else {
            zoomFactor *= 0.9f;
        }

        zoomFactor = Math.max(MIN_ZOOM, Math.min(MAX_ZOOM, zoomFactor));

        CustomJPanel selectedPanel = getSelectedPanel();
        selectedPanel.setZoomFactor(zoomFactor);
        selectedPanel.repaint();
    }

    private CustomJPanel getSelectedPanel() {
        JTabbedPane tabbedPane = MainFrame.getInstance().getTabovi();
        return (CustomJPanel) tabbedPane.getSelectedComponent();
    }

}
