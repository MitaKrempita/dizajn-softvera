package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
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

public class EditElementState implements State {

    private Point pressPoint;
    private Room room;
    private JTabbedPane tabovi;
    private RoomView selectedTab;

    private MouseAdapter mouseAdapter;

    @Override
    public void handleClick(MouseEvent e) {


        tabovi = MainFrame.getInstance().getTabovi();
        selectedTab = (RoomView) tabovi.getSelectedComponent();
        room = (Room) MainFrame.getInstance().getDraftTree().getSelectedNode().getDraftNode();

        if (mouseAdapter != null) {
            selectedTab.removeMouseListener(mouseAdapter);
        }

        mouseAdapter = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent event) {
                pressPoint = event.getPoint();

                for (RoomElement roomElement : room.getFurniture()) {
                    if (roomElement.getRectangle().contains(pressPoint)) {
                        roomElement.setSelected(true);

                        int width, height;
                        try {
                            width = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite novu širinu elementa"));
                            height = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite novu visinu elementa"));
                        } catch (NumberFormatException ex) {
                            throw new RuntimeException(ex);
                        } catch (HeadlessException ex) {
                            throw new RuntimeException(ex);
                        }


                        System.out.println("Pravougaonik u selektu " + roomElement.getRectangle() + " " + roomElement);
                        roomElement.setDimension(new Dimension(width, height));
                        roomElement.setSelected(false);


                    } else {
                        roomElement.setSelected(false);
                    }
                }
                selectedTab.repaint();
            }
        };

        selectedTab.addMouseListener(mouseAdapter);

    }

    @Override
    public void handleScroll(MouseWheelEvent e) {

    }
}
