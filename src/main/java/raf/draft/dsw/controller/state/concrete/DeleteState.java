package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.Iterator;

public class DeleteState implements State {

    private CustomJPanel selectedTab;
    private Room room;


    @Override
    public void handleClick(MouseEvent e) {
        selectedTab = (CustomJPanel) MainFrame.getInstance().getTabovi().getSelectedComponent();
        room = selectedTab.getRoom();
        int flag =0;
        for(RoomElement roomElement: room.getFurniture())
        {
            if(roomElement.isSelected())
                flag++;
        }
        if(flag == 0) {
            selectedTab.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent event) {
                    Iterator<RoomElement> iterator = selectedTab.getRoom().getFurniture().iterator();

                    while (iterator.hasNext()) {
                        RoomElement roomElement = iterator.next();

                        if (roomElement.getRectangle().contains(event.getPoint())) {
                            iterator.remove();
                            selectedTab.getHashMap().entrySet().removeIf(entry -> entry.getValue() == roomElement);
                            selectedTab.repaint();
                            selectedTab.getRoom().getFurniture().remove(roomElement);
                            selectedTab.getRoom().removeChild(roomElement);
                            break;
                        }
                    }
                }

            });
        }
        else {
            if (selectedTab != null) {
                Iterator<RoomElement> iterator = selectedTab.getRoom().getFurniture().iterator();

                while (iterator.hasNext()) {
                    RoomElement roomElement = iterator.next();
                    if (roomElement.isSelected()) {
                        iterator.remove();

                        selectedTab.getHashMap().entrySet().removeIf(entry -> entry.getValue() == roomElement);
                        selectedTab.getRoom().getFurniture().remove(roomElement);
                        selectedTab.getRoom().removeChild(roomElement);

                    }
                }

            }
        }
        selectedTab.repaint();
    }
    @Override
    public void handleScroll(MouseWheelEvent e) {

    }
}
