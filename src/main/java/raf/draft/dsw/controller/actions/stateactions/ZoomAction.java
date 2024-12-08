package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.MainFrame;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseWheelEvent;

public class ZoomAction extends AbstractStateAction {
    private float zoomFactor = 1.0f;
    private final float MIN_ZOOM = 0.5f;
    private final float MAX_ZOOM = 2.0f;

    public ZoomAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F1, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/zoom.png"));
        putValue(NAME, "Zoom");
        putValue(SHORT_DESCRIPTION, "Zoom In/Out");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    }

    public void handleMouseWheel(MouseWheelEvent e) {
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
