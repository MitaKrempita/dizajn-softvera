package raf.draft.dsw.controller.state.concrete;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.controller.state.State;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;

import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.structures.elements.Bathtub;
import raf.draft.dsw.model.structures.elements.Bed;
import raf.draft.dsw.model.structures.elements.Boiler;
import raf.draft.dsw.model.structures.elements.*;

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

    private Bathtub bathtub;
    private Bed bed;
    private Boiler boiler;
    private Closet closet;
    private Door door;
    private Sink sink;
    private Table table;
    private Toilet toilet;
    private WashingMachine washingMachine;

    private static JMenuItem selectedOption;

    public static void setSelectedOption(JMenuItem option) {
        selectedOption = option;
    }

    @Override
    public void handleClick(MouseEvent e) {
        System.out.println("MJAUUUU");
        RoomView selectedTab = (RoomView) MainFrame.getInstance().getTabovi().getSelectedComponent();

                point = new Point((int) (e.getX() / selectedTab.getZoomFactor()), (int) (e.getY() / selectedTab.getZoomFactor()));
                System.out.println(point);

                String widthStr = JOptionPane.showInputDialog(null, "Unesite širinu elementa (cm)");
                String heightStr = JOptionPane.showInputDialog(null, "Unesite visinu elementa (cm)");

                try {
                    int width = Integer.parseInt(widthStr);
                    int height = Integer.parseInt(heightStr);

                    addingRoomElement(selectedOption, width, height);
                    selectedTab.repaint();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Neispravan unos za širinu ili visinu!");
                }
            }


    @Override
    public void handleScroll(MouseWheelEvent e) {
    }

    private void addingRoomElement(JMenuItem option, int width, int height) {
        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
        RoomView selectedTab = (RoomView) MainFrame.getInstance().getTabovi().getSelectedComponent();

        if (selected != null) {
            DraftNode.DraftNodeType selectedType = selected.getDraftNode().getDraftNodeType();
            room = (Room) selected.getDraftNode();

            if (selectedType == DraftNode.DraftNodeType.ROOM) {
                RoomElement element = null;
                boolean intersects = false;

                Rectangle border = selectedTab.getRectangle();
                border = new Rectangle((int) (border.getX()*selectedTab.getZoomFactor()), (int) (border.getY()*selectedTab.getZoomFactor()), (int) (border.getWidth()*selectedTab.getZoomFactor())
                        , (int) (border.getHeight()*selectedTab.getZoomFactor()));
                if((border.contains(new Rectangle(
                        (int) (point.x * selectedTab.getZoomFactor()),
                        (int) (point.y *selectedTab.getZoomFactor()),
                        (int) ((width*selectedTab.getZoomFactor())/selectedTab.getRazlikaWid()),
                        (int) ((height*selectedTab.getZoomFactor())/selectedTab.getRazlikaHei()))))) {
                    System.out.println(border);
                    for (RoomElement roomElement : room.getFurniture()) {
                        if ((roomElement.getRectangle().intersects(new Rectangle(
                                (int) (point.x * selectedTab.getZoomFactor()),
                                (int) (point.y * selectedTab.getZoomFactor()),
                                (int) ((width * selectedTab.getZoomFactor()) / selectedTab.getRazlikaWid()),
                                (int) ((height * selectedTab.getZoomFactor()) / selectedTab.getRazlikaHei()))))) {
                            intersects = true;
                        }

                    }
                }
                else intersects=true;
                System.out.println(border);

                if(!intersects) {
                    for (Opcije opcija : Opcije.values()) {
                        if (option.getText().equals(opcija.name())) {
                            try {
                                Class<? extends RoomElement> clazz = opcija.getRoomElementClass();
                                Constructor<? extends RoomElement> constructor = clazz.getConstructor(
                                        String.class, DraftNode.class, Point.class, Dimension.class, double.class);

                                element = constructor.newInstance(
                                        option.getText() + random.nextInt(0, 50000), selected.getDraftNode(),
                                        new Point((int) (point.x), (int) (point.y)),
                                        new Dimension(width, height), 0);
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }
                            break;
                        }
                    }
                }
                if (element != null) {

                    if(option.getText().equals(Opcije.Bathtub.toString())) {
                        bathtub = new Bathtub(element.getOpcije().toString(), this.room, element.getLocation(), element.getDimension(),element.getRotation());
                        room.addChild(bathtub);
                    }
                    else if(option.getText().equals(Opcije.Bed.toString())) {
                        bed = new Bed(element.getOpcije().toString(), this.room, element.getLocation(), element.getDimension(),element.getRotation());
                        room.addChild(bed);
                    }

                    else if(option.getText().equals(Opcije.Boiler.toString())) {
                        boiler = new Boiler(element.getOpcije().toString(), this.room, element.getLocation(), element.getDimension(),element.getRotation());
                        room.addChild(boiler);
                    }

                    else if(option.getText().equals(Opcije.Closet.toString())) {
                        closet = new Closet(element.getOpcije().toString(), this.room, element.getLocation(), element.getDimension(),element.getRotation());
                        room.addChild(closet);
                    }

                    else if(option.getText().equals(Opcije.Door.toString())) {
                        door = new Door(element.getOpcije().toString(), this.room, element.getLocation(), element.getDimension(),element.getRotation());
                        room.addChild(door);
                    }

                    else if(option.getText().equals(Opcije.Sink.toString())) {
                        sink = new Sink(element.getOpcije().toString(), this.room, element.getLocation(), element.getDimension(),element.getRotation());
                        room.addChild(sink);
                    }

                    else if(option.getText().equals(Opcije.Table.toString())) {
                        table = new Table(element.getOpcije().toString(), this.room, element.getLocation(), element.getDimension(),element.getRotation());
                        room.addChild(table);
                    }

                    else if(option.getText().equals(Opcije.Toilet.toString())) {
                        toilet = new Toilet(element.getOpcije().toString(), this.room, element.getLocation(), element.getDimension(),element.getRotation());
                        room.addChild(toilet);
                    }

                    else if(option.getText().equals(Opcije.WashingMachine.toString())) {
                        washingMachine = new WashingMachine(element.getOpcije().toString(), this.room, element.getLocation(), element.getDimension(),element.getRotation());
                        room.addChild(washingMachine);
                    }


                }
            } else {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_CREATION_MUST_HAVE_SELECTED_PROJECT_OR_BUILDING);
            }
        } else {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_CREATION_MUST_HAVE_SELECTED_PROJECT_OR_BUILDING);
        }
    }


}
