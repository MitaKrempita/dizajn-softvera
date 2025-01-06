package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.painter.Painter;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.Iterator;

public class DeleteState implements State {

    private RoomView selectedTab;
    private Room room;


    @Override
    public void handleClick(MouseEvent e) {
        selectedTab = (RoomView) MainFrame.getInstance().getTabovi().getSelectedComponent();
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

                    for (RoomElement roomElement : selectedTab.getRoom().getFurniture()) {
                        if (roomElement.getRectangle().contains(event.getPoint())) {

                            selectedTab.getHashMap().entrySet().removeIf(entry -> entry.getValue() == roomElement);
                            selectedTab.repaint();
                            int j = 0;
                            Painter painter = null;
                            System.out.println("VAN FORA UJAAAA:" + selectedTab.getRoom().getFurniture());
                            for (int i = 0; i < selectedTab.getRoom().getFurniture().size(); i++) {
                                System.out.println(selectedTab.getRoom().getFurniture().get(i) + " " + (roomElement));
                                System.out.println(selectedTab.getRoom().getFurniture().get(i).equals(roomElement));
                                if (selectedTab.getRoom().getFurniture().get(i).equals(roomElement)) {
                                    j = i;
                                    System.out.println(selectedTab.getRoom().getFurniture().get(i) + " " + roomElement);
                                    painter = selectedTab.getElementPainters().get(j);
                                }

                            }
                            selectedTab.getHashMap().remove(painter);
                            selectedTab.getElementPainters().remove(painter);
                            selectedTab.getRoom().getFurniture().remove(roomElement);
                            selectedTab.getRoom().removeChild(roomElement);
                            MainFrame.getInstance().getDraftTree().updateTreeView();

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
                        MainFrame.getInstance().getDraftTree().updateTreeView();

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
