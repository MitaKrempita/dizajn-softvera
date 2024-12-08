package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.controller.actions.AbstractRoomAction;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class MoveAction  extends AbstractStateAction {
    private boolean isDragging = false;
    private Point dragStartPoint = null;
    private Point point = null;
    private List<RoomElement> selectedElements = new ArrayList<>();
    private Room room;
    private CustomJPanel selectedTab;
    private List<Point> pravogaonici = new ArrayList<>();
    public MoveAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F1, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/move.png"));
        putValue(NAME, "Move");
        putValue(SHORT_DESCRIPTION, "Move");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        selectedTab = (CustomJPanel) MainFrame.getInstance().getTabovi().getSelectedComponent();
        room = selectedTab.getRoom();
        for(RoomElement element : room.getFurniture()) {
            if(element.isSelected()) {
                selectedElements.add(element);
                pravogaonici.add(element.getLocation());
            }
        }
        if(selectedElements.isEmpty())
        {
            MoveRoom(e);
        }
        else
        {
            MoveElement(e);
        }

    }
    public void MoveElement(ActionEvent e) {
        selectedTab.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent me) {
                point = me.getPoint();
               // point.x = (int) (point.x * selectedTab.getZoomFactor());
               //  point.y = (int) (point.y * selectedTab.getZoomFactor());
                dragStartPoint = new Point(point);
                isDragging = true;
            }
            @Override
            public void mouseReleased(MouseEvent me) {
                if (isDragging) {
                    isDragging = false;
                    snapToEdges();
                    selectedTab.repaint();
                    selectedElements.clear();
                    pravogaonici.clear();
                }
            }
        });
        selectedTab.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent me) {
                if (isDragging) {
                    int deltaX = me.getX() - point.x;
                    int deltaY = me.getY() - point.y;
                    int flag = 0;
                    List<RoomElement> revertedElements = new ArrayList<>();
                    for (RoomElement element : selectedElements) {
                        Point newLocation = new Point(element.getLocation().x + deltaX, element.getLocation().y + deltaY);

                        if (!checkCollision(element, newLocation)) {
                            element.setLocation(newLocation);
                        } else {
                            revertedElements.add(element);

                        }
                    }
                    for (RoomElement element : revertedElements) {
                        System.out.println(pravogaonici);
                        System.out.println(element.getLocation());
                        element.setLocation(pravogaonici.get(selectedElements.indexOf(element)));
                        System.out.println(element.getLocation());
                    }


                    point = me.getPoint();
                    selectedTab.repaint();
                }

            }
        });
    }
    public void MoveRoom(ActionEvent e) {
        selectedTab.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent me) {
                point = me.getPoint();
                isDragging = true;
            }

            @Override
            public void mouseReleased(MouseEvent me) {
                if (isDragging) {
                    isDragging = false;
                    selectedTab.repaint();

                    selectedElements.clear();
                }
            }
        });

        selectedTab.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent me) {
                if (isDragging) {

                }
            }
        });
    }

    public void snapToEdges()
    {

    }
    private boolean checkCollision(RoomElement movingElement, Point newLocation) {
        for (RoomElement otherElement : room.getFurniture()) {
            if (!otherElement.equals(movingElement)) {
                if(otherElement.getRectangle().intersects(movingElement.getRectangle()))
                    return true;
            }
        }
        return false;
    }


}
