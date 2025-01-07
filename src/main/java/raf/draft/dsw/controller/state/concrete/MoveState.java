package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.commands.AbstractCommand;
import raf.draft.dsw.controller.commands.implementation.MoveElementCommand;
import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;

public class MoveState implements State {
    private boolean isDragging = false;
    private Point dragStartPoint = null;
    private Point dragEndPoint = null;
    private Point point = null;
    private List<RoomElement> selectedElements = new ArrayList<>();
    private Room room;
    private RoomView selectedTab;
    private List<Point> pravogaonici = new ArrayList<>();
    private JTabbedPane tabovi;
    private MouseAdapter mouseAdapter;
    private MouseMotionAdapter mouseMotionAdapter;

    @Override
    public void handleClick(MouseEvent e) {

        tabovi = MainFrame.getInstance().getTabovi();
        selectedTab = (RoomView) tabovi.getSelectedComponent();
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

    private void MoveElement(MouseEvent e) {
        selectedTab.removeMouseListener(mouseAdapter);
        selectedTab.removeMouseMotionListener(mouseMotionAdapter);

        mouseAdapter = new MouseAdapter() {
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
                    System.out.println("Selected NUMBER: " +selectedElements.size());
                    for(RoomElement element : selectedElements) {
                        System.out.println("element: " +element);
                        element.setEndLocation(element.getLocation());
                        AbstractCommand moveCommand = new MoveElementCommand(element,element.getStartLocation(),element.getEndLocation());
                        ApplicationFramework.getInstance().getCommandManager().addCommand(moveCommand);
                        //element.setStartLocation(element.getLocation());
                    }
                    selectedTab.repaint();
                    //selectedElements.clear();
                    pravogaonici.clear();
                }
            }
        };

        mouseMotionAdapter = new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent me) {
                if (isDragging) {
                    int deltaX = me.getX() - point.x;
                    int deltaY = me.getY() - point.y;

                    List<RoomElement> revertedElements = new ArrayList<>();

                    for (RoomElement element : selectedElements) {
                        Point newLocation = new Point(element.getLocation().x + deltaX, element.getLocation().y + deltaY);

                        if (!checkCollision(element, newLocation)) {
                            dragEndPoint = newLocation;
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
        };
        selectedTab.addMouseListener(mouseAdapter);
        selectedTab.addMouseMotionListener(mouseMotionAdapter);

    }
    private void MoveRoom(MouseEvent e) {
        selectedTab.removeMouseListener(mouseAdapter);
        selectedTab.removeMouseMotionListener(mouseMotionAdapter);

        mouseAdapter = new MouseAdapter() {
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
                }
            }
        };

        mouseMotionAdapter = new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent me) {
                if (isDragging) {
                    int deltaX = me.getX() - point.x;
                    int deltaY = me.getY() - point.y;
                    for (RoomElement element : room.getFurniture()) {
                        Point currentLocation = element.getLocation();
                        Point newLocation = new Point(currentLocation.x + deltaX, currentLocation.y + deltaY);
                        element.setLocation(newLocation);
                    }
                    Rectangle2D bounds = selectedTab.getRootRect();
                    selectedTab.getRootRect().setRect(bounds.getX()+ deltaX,bounds.getY()+deltaY,bounds.getWidth(),bounds.getHeight());
                    point = me.getPoint();
                    selectedTab.repaint();
                }
            }
        };

        selectedTab.addMouseListener(mouseAdapter);
        selectedTab.addMouseMotionListener(mouseMotionAdapter);
    }

    private void snapToEdges() {
        int snapThreshold = 10;
        int bufferDistance = 1;

        for (RoomElement element : selectedElements) {
            Rectangle elementRect = element.getRectangle();
            Rectangle rootBounds = selectedTab.getRootRect().getBounds();

            int elementX = elementRect.x;
            int elementY = elementRect.y;
            int elementWidth = elementRect.width;
            int elementHeight = elementRect.height;
            if (Math.abs(elementX - rootBounds.x) <= snapThreshold) {
                element.setEndLocation(new Point(rootBounds.x + bufferDistance, elementY));
            }
            else if (Math.abs(elementX + elementWidth - rootBounds.x - rootBounds.width) <= snapThreshold) {
                element.setEndLocation(new Point(rootBounds.x + rootBounds.width - elementWidth - bufferDistance, elementY));
            }
            if (Math.abs(elementY - rootBounds.y) <= snapThreshold) {
                element.setEndLocation(new Point(elementX, rootBounds.y + bufferDistance));
            }
            else if (Math.abs(elementY + elementHeight - rootBounds.y - rootBounds.height) <= snapThreshold) {
                element.setEndLocation(new Point(elementX, rootBounds.y + rootBounds.height - elementHeight - bufferDistance));
            }
        }
    }

    private boolean checkCollision(RoomElement movingElement, Point newLocation) {
        for (RoomElement otherElement : room.getFurniture()) {
            if (!otherElement.equals(movingElement)) {
                if(otherElement.getRectangle().intersects(movingElement.getRectangle()))
                    return true;
            }
        }
        if(!selectedTab.getRootRect().contains(movingElement.getRectangle()))
        {
            return true;
        }
        return false;
    }
    @Override
    public void handleScroll(MouseWheelEvent e) {

    }
}
