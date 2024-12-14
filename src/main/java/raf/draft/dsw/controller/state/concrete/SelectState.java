package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.MouseWheelEvent;

public class SelectState implements State {
    private Point pressPoint;
    private boolean isDragging;
    private Room room;
    private JTabbedPane tabovi;
    private CustomJPanel selectedTab;

    private MouseAdapter mouseAdapter;
    private MouseMotionAdapter mouseMotionAdapter;

    public SelectState() {
        this.pressPoint = new Point();
        this.isDragging = false;
    }

    @Override
    public void handleClick(MouseEvent e) {

        tabovi = MainFrame.getInstance().getTabovi();
        Component selectedComponent = tabovi.getSelectedComponent();
        if (selectedComponent instanceof JScrollPane) {
            JScrollPane scrollPane = (JScrollPane) selectedComponent;
            selectedTab = (CustomJPanel) scrollPane.getViewport().getView();
        } else if (selectedComponent instanceof CustomJPanel) {
            selectedTab = (CustomJPanel) selectedComponent;
        } else {
            throw new IllegalStateException("Selected component is not a JScrollPane or CustomJPanel.");
        }
        room = (Room) MainFrame.getInstance().getDraftTree().getSelectedNode().getDraftNode();

        if (mouseAdapter != null) {
            selectedTab.removeMouseListener(mouseAdapter);
        }
        if (mouseMotionAdapter != null) {
            selectedTab.removeMouseMotionListener(mouseMotionAdapter);
        }

        mouseAdapter = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent event) {
                System.out.println("PRITISNUT");
                pressPoint = event.getPoint();
                isDragging = false;


                for (RoomElement roomElement : room.getFurniture()) {
                    if (roomElement.getRectangle().contains(pressPoint)) {
                        roomElement.setSelected(true);
                        System.out.println("Pravougaonik u selektu " +roomElement.getRectangle() + " " + roomElement);


                    } else {
                        roomElement.setSelected(false);
                    }
                }
                selectedTab.repaint();
            }

            @Override
            public void mouseReleased(MouseEvent event) {
                System.out.println("Mouse Released - Stopping Action");

                selectedTab.removeMouseListener(mouseAdapter);
                selectedTab.removeMouseMotionListener(mouseMotionAdapter);

                isDragging = false;
            }
        };

        mouseMotionAdapter = new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent event) {
                System.out.println("SIRENJE");
                if (!isDragging) {
                    isDragging = true;
                }

                Point releasePoint = event.getPoint();

                int x1 = Math.min(pressPoint.x, releasePoint.x);
                int y1 = Math.min(pressPoint.y, releasePoint.y);
                int width = Math.abs(pressPoint.x - releasePoint.x);
                int height = Math.abs(pressPoint.y - releasePoint.y);

                Rectangle selectionRectangle = new Rectangle(x1, y1, width, height);


                for (RoomElement roomElement : room.getFurniture()) {
                    if (roomElement.getRectangle().intersects(selectionRectangle)) {
                        System.out.println("Pravougaonik u selektu " +roomElement.getRectangle());
                        roomElement.setSelected(true);
                    } else {
                        roomElement.setSelected(false);
                    }
                }

                selectedTab.repaint();
            }
        };

        selectedTab.addMouseListener(mouseAdapter);
        selectedTab.addMouseMotionListener(mouseMotionAdapter);
    }
    @Override
    public void handleScroll(MouseWheelEvent e) {

    }
}
