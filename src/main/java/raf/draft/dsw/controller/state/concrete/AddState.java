package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;
import raf.draft.dsw.model.messages.WarningCode;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.lang.reflect.Constructor;
import java.util.Random;

public class AddState implements State {

    private Random random = new Random();
    private Point point;
    private Room room;

    private static JMenuItem selectedOption;

    public static void setSelectedOption(JMenuItem option) {
        selectedOption = option;
    }

    @Override
    public void handleClick(MouseEvent e) {
        System.out.println("MJAUUUU");
        Component selectedComponent = MainFrame.getInstance().getTabovi().getSelectedComponent();

        if (selectedComponent instanceof JScrollPane) {
            JScrollPane scrollPane = (JScrollPane) selectedComponent;

            Component viewportComponent = scrollPane.getViewport().getView();

            if (viewportComponent instanceof CustomJPanel) {
                CustomJPanel selectedTab = (CustomJPanel) viewportComponent;


                point = new Point((int) (e.getX() / selectedTab.getZoomFactor()), (int) (e.getY() / selectedTab.getZoomFactor()));
                System.out.println(point);

                String widthStr = JOptionPane.showInputDialog(null, "Unesite širinu");
                String heightStr = JOptionPane.showInputDialog(null, "Unesite visinu");

                try {
                    int width = Integer.parseInt(widthStr);
                    int height = Integer.parseInt(heightStr);

                    addingRoomElement(selectedOption, width, height);
                    selectedTab.repaint();
                    selectedTab.removeMouseListener(selectedTab.getMouseListeners()[0]);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Neispravan unos za širinu ili visinu!");
                }
            }
        }
    }

    @Override
    public void handleScroll(MouseWheelEvent e) {
    }

    private void addingRoomElement(JMenuItem option, int width, int height) {
        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();

        if (selected != null) {
            DraftNode.DraftNodeType selectedType = selected.getDraftNode().getDraftNodeType();
            room = (Room) selected.getDraftNode();

            if (selectedType == DraftNode.DraftNodeType.ROOM) {
                RoomElement element = null;

                for (Opcije opcija : Opcije.values()) {
                    if (option.getText().equals(opcija.name())) {
                        try {
                            Class<? extends RoomElement> clazz = opcija.getRoomElementClass();
                            Constructor<? extends RoomElement> constructor = clazz.getConstructor(
                                    String.class, DraftNode.class, Point.class, Dimension.class, double.class);

                            element = constructor.newInstance(
                                    "New Element" + random.nextInt(0, 50000), selected.getDraftNode(),
                                    new Point((int) (point.x / 2), (int) (point.y / 2)),
                                    new Dimension(width, height), 0);
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                        break;
                    }
                }

                if (element != null) {
                    int flag = 0;
                    for (RoomElement roomElement : room.furniture) {
                        if (roomElement.equals(element)) {
                            flag++;
                        }
                    }

                    if (flag == 0) {
                        room.furniture.add(element);
                    }

                    MainFrame.getInstance().getDraftTree().addChild(selected, DraftNode.DraftNodeType.ROOM_ELEMENT);
                }
            } else {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_CREATION_MUST_HAVE_SELECTED_PROJECT_OR_BUILDING);
            }
        } else {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_CREATION_MUST_HAVE_SELECTED_PROJECT_OR_BUILDING);
        }
    }
}
