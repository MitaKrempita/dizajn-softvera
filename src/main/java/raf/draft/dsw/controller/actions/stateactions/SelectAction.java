package raf.draft.dsw.controller.actions.stateactions;

import com.sun.tools.javac.Main;
import raf.draft.dsw.controller.actions.AbstractRoomAction;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

import static com.sun.java.accessibility.util.AWTEventMonitor.addMouseListener;

public class SelectAction extends AbstractStateAction {
    private Point point;
    private Rectangle selectionRectangle;
    private boolean isDragging;
    private Room room;
    private JTabbedPane tabovi;
    private CustomJPanel selectedTab;
    private boolean isActionExecuted = false;

    public SelectAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F1, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/select.png"));
        putValue(NAME, "Select");
        putValue(SHORT_DESCRIPTION, "Select");
        this.point = new Point();
        this.selectionRectangle = null;
        this.isDragging = false;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (isActionExecuted) {

        }
        isActionExecuted = true;
        tabovi = MainFrame.getInstance().getTabovi();
        selectedTab = (CustomJPanel) tabovi.getSelectedComponent();
        selectedTab.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent mis) {
                point.setLocation(mis.getX(),mis.getY());
                System.out.println(point);

                selectedTab.removeMouseListener(this);
            }
        });
    }
}