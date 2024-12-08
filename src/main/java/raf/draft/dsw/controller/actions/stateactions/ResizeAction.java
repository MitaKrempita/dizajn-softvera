package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.controller.actions.AbstractRoomAction;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ResizeAction extends AbstractStateAction {
    private Point pressPoint;
    private boolean isResizing;
    private Room room;
    private JTabbedPane tabovi;
    private CustomJPanel selectedTab;
    private RoomElement roomElement;

    private MouseAdapter mouseAdapter;
    private MouseMotionAdapter mouseMotionAdapter;

    public ResizeAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F1, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/increase.png"));
        putValue(NAME, "Resize");
        putValue(SHORT_DESCRIPTION, "Resize");
        this.pressPoint = new Point();
        this.isResizing = false;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        tabovi = MainFrame.getInstance().getTabovi();
        selectedTab = (CustomJPanel) tabovi.getSelectedComponent();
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
                pressPoint = event.getPoint();
                //pressPoint.x = (int) (pressPoint.x * selectedTab.getZoomFactor());
               // pressPoint.y = (int) (pressPoint.y * selectedTab.getZoomFactor());
                isResizing = false;
                System.out.println();
                for (RoomElement roomElement1 : room.getFurniture()) {
                    Rectangle bounds = roomElement1.getRectangle();
                    if (bounds.contains(pressPoint) &&
                            Math.abs(pressPoint.x - (bounds.x + bounds.width)) <= 20 &&
                            Math.abs(pressPoint.y - (bounds.y + bounds.height)) <= 20 && roomElement1.isSelected()) {
                        isResizing = true;
                        roomElement = roomElement1;
                        break;
                    }
                }
                selectedTab.repaint();
            }

            @Override
            public void mouseReleased(MouseEvent event) {
                selectedTab.removeMouseListener(mouseAdapter);
                selectedTab.removeMouseMotionListener(mouseMotionAdapter);

                isResizing = false;
            }
        };

        mouseMotionAdapter = new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent event) {
                if(isResizing)
                {
                    System.out.println("Resizing...");

                    Point draggingPoint = event.getPoint();

                    int widthChange = draggingPoint.x - pressPoint.x;
                    int heightChange = draggingPoint.y - pressPoint.y;

                    int newWidth = (int) (roomElement.getDimension().width + widthChange);
                    int newHeight = (int) (roomElement.getDimension().height + heightChange);

                    int minWidth = Math.max((int)(selectedTab.getWidth() * 0.02), 5);
                    int minHeight = Math.max((int)(selectedTab.getHeight() * 0.02), 5);

                    newWidth = Math.max(newWidth, minWidth);
                    newHeight = Math.max(newHeight, minHeight);
                    System.out.println(newHeight + "   " + newWidth);

                    roomElement.setDimension(new Dimension(newWidth, newHeight));

                    roomElement.refreshRectangle();

                    selectedTab.repaint();

                    pressPoint = draggingPoint;
                }
            }
        };

        selectedTab.addMouseListener(mouseAdapter);
        selectedTab.addMouseMotionListener(mouseMotionAdapter);
    }
}
