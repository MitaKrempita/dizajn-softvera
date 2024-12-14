package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.reflect.Constructor;
import java.util.Random;

public class AddState implements State {

    private JTabbedPane tabovi;
    private CustomJPanel selectedTab;
    private Random random = new Random();
    private Point point;
    private JMenuItem selectedOption;
    private Room room;

    @Override
    public void handleClick(MouseEvent e) {
//        selectedOption = option;
//
//        String widthStr = JOptionPane.showInputDialog(null, "Unesite širinu");
//        String heightStr = JOptionPane.showInputDialog(null, "Unesite visinu");
//
//        int width = Integer.parseInt(widthStr);
//        int height = Integer.parseInt(heightStr);
//
//        tabovi = MainFrame.getInstance().getTabovi();
//        selectedTab = (CustomJPanel) tabovi.getSelectedComponent();
//
//        selectedTab.addMouseListener(new MouseAdapter() {
//            @Override
//            public void mouseClicked(MouseEvent mis) {
//                point = new Point((int) (mis.getX()/selectedTab.getZoomFactor()), (int) (mis.getY()/selectedTab.getZoomFactor()));
//                addingRoomElement(selectedOption, width, height);
//                selectedTab.removeMouseListener(this);
//            }
//        });


    }

    @Override
    public void handleScroll(MouseWheelEvent e) {

    }
//
//    private void input(MouseEvent e){
//        JButton sourceButton = (JButton) e.getSource();
//        JPopupMenu popupMenu = new JPopupMenu();
//
//        popunjavanje(sourceButton, popupMenu);
//        popupMenu.show(sourceButton, -popupMenu.getPreferredSize().width, sourceButton.getHeight() / 2);
//    }

    private void popunjavanje(JButton sourceButton, JPopupMenu popupMenu) {
        for (int i = 0; i < Opcije.values().length; i++) {
            JMenuItem option = new JMenuItem(Opcije.values()[i].name());
            option.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    selectedOption = option;

                    String widthStr = JOptionPane.showInputDialog(null, "Unesite širinu");
                    String heightStr = JOptionPane.showInputDialog(null, "Unesite visinu");

                    try {
                        int width = Integer.parseInt(widthStr);
                        int height = Integer.parseInt(heightStr);

                        tabovi = MainFrame.getInstance().getTabovi();
                        selectedTab = (CustomJPanel) tabovi.getSelectedComponent();

                        selectedTab.addMouseListener(new MouseAdapter() {
                            @Override
                            public void mouseClicked(MouseEvent mis) {
                                point = new Point((int) (mis.getX()/selectedTab.getZoomFactor()), (int) (mis.getY()/selectedTab.getZoomFactor()));
                                addingRoomElement(selectedOption, width, height);
                                selectedTab.removeMouseListener(this);
                            }
                        });
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Neispravan unos za širinu ili visinu!");
                    }
                }
            });
            popupMenu.add(option);
        }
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
                            int flag =0;

                            for(RoomElement roomElement : room.furniture)
                            {
                                System.out.println("Uso");

                                if (roomElement.getRectangle().intersects(new Rectangle( (int) (point.x * selectedTab.getZoomFactor()),
                                        (int) (point.y *selectedTab.getZoomFactor()),
                                        (int) ((width*selectedTab.getZoomFactor())/selectedTab.getRazlikaWid()),
                                        (int) ((height*selectedTab.getZoomFactor())/selectedTab.getRazlikaHei()))))  {
                                    System.out.println("Preklapa se");
                                    flag++;
                                }

                            }
                            if(flag==0)
                            {
                                element = constructor.newInstance(
                                        "New Element" + random.nextInt(0, 50000), selected.getDraftNode(), new Point(
                                                (int) (point.x / selectedTab.getRazlikaX()),
                                                (int) (point.y / selectedTab.getRazlikaY())
                                        ),
                                        new Dimension(width, height), 0);
                                System.out.println(point);
                                System.out.println(element.getRectangle());
                            }
                            else System.out.println("PREKLAPA SE MAJMUNEEEE");


                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                        break;
                    }
                }

                if (element != null) {
                    element.setOpcije(Opcije.valueOf(option.getText()));

                    int flag = 0;
                    for (int i = 0; i < room.furniture.size(); i++) {
                        if (room.furniture.get(i).equals(element)) {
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
