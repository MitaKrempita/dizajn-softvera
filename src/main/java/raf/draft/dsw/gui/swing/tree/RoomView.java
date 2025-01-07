package raf.draft.dsw.gui.swing.tree;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.RoomListener;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.painter.Painter;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;
import raf.draft.dsw.model.structures.elements.*;

import javax.accessibility.AccessibleContext;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Getter
@Setter
public class RoomView extends JPanel implements ISubscriber {
    @JsonIgnore
    private AccessibleContext accessibleContext;
    private JTabbedPane tabovi;
    @JsonIgnore private Building otac;
    private Room room;
    private Dimension dimension;
    private boolean novajlija;
    private Painter elementPainter;
    private List<Painter> elementPainters = new ArrayList<>();
    private float razlikaWid = 0, razlikaHei = 0;
    private float razlikaX = 1, razlikaY = 1;
    private int prevHeight = 1;
    private int prevWidth = 1;
    private int flag = 0;
    private HashMap<Painter, RoomElement> hashMap = new HashMap<>();
    private Rectangle rectangle;
    private float zoomFactor = 1.0f;
    private Rectangle2D rootRect;
    private List<Prototype> copiedItems = new ArrayList<>();
    private final int pasteOffset = 20;

    public RoomView(JTabbedPane tabovi)
    {
        this.tabovi = tabovi;
    }

    public RoomView(DraftNode odabran, Building otac, Dimension dimension, boolean novajlija) {
        this.room = (Room) odabran;
        this.otac = otac;
        this.dimension = dimension;
        this.novajlija = novajlija;
        this.rectangle = new Rectangle();

        addMouseWheelListener(this::handleZoom);
        Timer zoomStopTimer = new Timer(500, e -> stopZooming());
        zoomStopTimer.setRepeats(false);
        this.addMouseListener(new RoomListener());

    }

    public RoomView(Painter elementPainter) {
        this.elementPainter = elementPainter;
        setLayout(null);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D) g;
        g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Graphics2D g2DZoom = (Graphics2D) g2D.create();
        g2DZoom.scale(zoomFactor, zoomFactor);
            for (int i = 0; i < elementPainters.size(); i++) {
                if (!hashMap.containsKey(elementPainters.get(i))) {
                    System.out.println(elementPainters);
                    System.out.println("Sobica "+room.getFurniture());
                    hashMap.put(elementPainters.get(i), room.getFurniture().get(i));
                    System.out.println(hashMap);
                }
            }

        for (Painter painter : elementPainters) {
            if (hashMap.containsKey(painter)) {
                RoomElement roomElement = hashMap.get(painter);

                Graphics2D elementG2D = (Graphics2D) g2DZoom.create();

                elementG2D = painter.RotateDrawing(elementG2D, roomElement);

                if (roomElement.isSelected()) {
                    elementG2D.setColor(Color.RED);
                } else {
                    elementG2D.setColor(Color.BLACK);
                }
                painter.paint(elementG2D);
                elementG2D.dispose();
            }
        }

        for (RoomElement roomElement : room.getFurniture()) {
            roomElement.refreshRectangle();
        }
        Border(g2DZoom);
        g2DZoom.dispose();

    }

    public void Border(Graphics2D g2D) {
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int w = dimension.width;
        int h = dimension.height;
        if (getHeight() != 0 && getWidth() != 0 && flag == 0) {
            flag++;
            prevHeight = getHeight();
            prevWidth = getWidth();
        }
        float actualW = 0, actualH = 0;
        int flag = 0;
        if (w == h) {
            actualW = 1;
            actualH = 1;
        } else if (w < h) {
            actualW = (float) w / (float) h;
            flag = 1;
        } else {
            actualH = (float) h / (float) w;
            flag = 2;
        }
        if (flag == 2)
            actualW = 1;
        else if (flag == 1) {
            actualH = 1;
        }
        float rectWidth = Math.round(panelWidth * actualW);
        float rectHeight = Math.round(panelHeight * actualH);

        float x = (panelWidth - rectWidth) / 2;
        float y = (panelHeight - rectHeight) / 2;
        if (rootRect == null || (rootRect.getX() == 0 && rootRect.getY() == 0)) {
            rootRect = new Rectangle2D.Float(x, y, rectWidth - 1, rectHeight - 1);
        }

        g2D.setColor(Color.BLACK);
        g2D.draw(rootRect);
        razlikaHei = h / rectHeight;
        razlikaWid = w / rectWidth;
        razlikaX = (float) getWidth() / prevWidth;
        razlikaY = (float) getHeight() / prevHeight;
        rectangle.setBounds((int) x, (int) y, (int) rectWidth, (int) rectHeight);
       room.setDimension(new Dimension((int) w, (int) h));
       room.setLocation(new Point((int) rootRect.getX(), (int) rootRect.getY()));
    }

    public void updatePanelWithNewRoom(DraftNode newRoom, Building parentBuilding) {
        this.room = (Room) newRoom;
        this.otac = parentBuilding;
        repaint();
    }

    private void handleZoom(MouseWheelEvent e) {
        int notches = e.getWheelRotation();

        if (notches < 0) {
            zoomFactor *= 1.1f;
        } else {
            zoomFactor *= 0.9f;
        }

        zoomFactor = Math.max(0.5f, Math.min(2.0f, zoomFactor));
        adjustRoomElements();
        repaint();
    }


    private void stopZooming() {
    }

    private void adjustRoomElements() {
        for (RoomElement roomElement : room.getFurniture()) {
            roomElement.setRectangle(new Rectangle((int) (roomElement.getLocation().x * zoomFactor * getRazlikaX()), (int) (roomElement.getLocation().y * zoomFactor * getRazlikaY())
                    , (int) ((roomElement.getDimension().width * zoomFactor) / getRazlikaWid()), (int) ((roomElement.getDimension().height * zoomFactor) / getRazlikaHei())));
            System.out.println(roomElement.getRectangle() + " " + roomElement);
        }
    }

    public void clearCopiedItems(){
        copiedItems.clear();
    }

    public void copySelectedItems() {
        List<RoomElement> selectedFurniture = new ArrayList<>();
        try {
            Room soba = (Room) MainFrame.getInstance().getDraftTree().getSelectedNode().getDraftNode();
            for (RoomElement roomElement : soba.getFurniture()) {
                if (roomElement.isSelected()) {
                    selectedFurniture.add(roomElement);
                }

            }
            for (int i = 0; i < selectedFurniture.size(); i++) {
                Prototype item = (Prototype) selectedFurniture.get(i);
                Prototype copiedItem = item.clone();
                if (copiedItem instanceof Bed bed) {

                    double newX = bed.getLocation().getX() + (double) pasteOffset;
                    double newY = bed.getLocation().getY() + (double) pasteOffset;
                    Point newLocation = new Point((int) newX, (int) newY);

                    bed.setLocation(newLocation);
                    copiedItems.add(bed);
                } else if (copiedItem instanceof Bathtub bathtub) {

                    double newX = bathtub.getLocation().getX() + (double) pasteOffset;
                    double newY = bathtub.getLocation().getY() + (double) pasteOffset;
                    Point newLocation = new Point((int) newX, (int) newY);

                    bathtub.setLocation(newLocation);
                    copiedItems.add(bathtub);
                } else if (copiedItem instanceof Boiler boiler) {

                    double newX = boiler.getLocation().getX() + (double) pasteOffset;
                    double newY = boiler.getLocation().getY() + (double) pasteOffset;
                    Point newLocation = new Point((int) newX, (int) newY);

                    boiler.setLocation(newLocation);
                    copiedItems.add(boiler);
                } else if (copiedItem instanceof Closet closet) {

                    double newX = closet.getLocation().getX() + (double) pasteOffset;
                    double newY = closet.getLocation().getY() + (double) pasteOffset;
                    Point newLocation = new Point((int) newX, (int) newY);

                    closet.setLocation(newLocation);
                    copiedItems.add(closet);
                } else if (copiedItem instanceof Door door) {

                    double newX = door.getLocation().getX() + (double) pasteOffset;
                    double newY = door.getLocation().getY() + (double) pasteOffset;
                    Point newLocation = new Point((int) newX, (int) newY);

                    door.setLocation(newLocation);
                    copiedItems.add(door);
                } else if (copiedItem instanceof Sink sink) {

                    double newX = sink.getLocation().getX() + (double) pasteOffset;
                    double newY = sink.getLocation().getY() + (double) pasteOffset;
                    Point newLocation = new Point((int) newX, (int) newY);

                    sink.setLocation(newLocation);
                    copiedItems.add(sink);
                } else if (copiedItem instanceof Table table) {

                    double newX = table.getLocation().getX() + (double) pasteOffset;
                    double newY = table.getLocation().getY() + (double) pasteOffset;
                    Point newLocation = new Point((int) newX, (int) newY);

                    table.setLocation(newLocation);
                    copiedItems.add(table);
                } else if (copiedItem instanceof Toilet toilet) {

                    double newX = toilet.getLocation().getX() + (double) pasteOffset;
                    double newY = toilet.getLocation().getY() + (double) pasteOffset;
                    Point newLocation = new Point((int) newX, (int) newY);

                    toilet.setLocation(newLocation);
                    copiedItems.add(toilet);
                } else if (copiedItem instanceof WashingMachine washingMachine) {

                    double newX = washingMachine.getLocation().getX() + (double) pasteOffset;
                    double newY = washingMachine.getLocation().getY() + (double) pasteOffset;
                    Point newLocation = new Point((int) newX, (int) newY);

                    washingMachine.setLocation(newLocation);
                    copiedItems.add(washingMachine);
                }

            }
        } catch (Exception e) {
            throw new NullPointerException();
        }

    }

    public void pasteCopiedItems(){
        for (int i = 0; i < copiedItems.size(); i++) {
            RoomElement element = (RoomElement) copiedItems.get(i);
            element.refreshRectangle();
        }
        repaint();

    }



    @Override
    public void updateSubscriber(String subscriberMessage) {
        if (subscriberMessage.contains("Dodavanje tabova")) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            OdaberiTabPoImenu(selected.getDraftNode().getName());
            DodelaTabova(selected);
            ObojiTabove();
        }
        if (subscriberMessage.contains("Repaint")) {
            repaint();
        }
    }

    private void OdaberiTabPoImenu(String ime) {
        for (int i = 0; i < tabovi.getTabCount(); i++) {
            if (tabovi.getTitleAt(i).equals(ime)) {
                tabovi.setSelectedIndex(i);
                return;
            }
        }
    }

    private void DodelaTabova(DraftTreeItem selected) {
        for (int i = 0; i < selected.getChildCount(); i++) {
            DraftTreeItem dete = (DraftTreeItem) selected.getChildAt(i);
            if (dete.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.BUILDING) {
                Color buildingColor = ((Building) dete.getDraftNode()).getColor();

                for (int j = 0; j < dete.getChildCount(); j++) {
                    DraftTreeItem unuce = (DraftTreeItem) dete.getChildAt(j);
                    String tabIme = unuce.getDraftNode().getName();
                    if (!daLiVecPostojiTab(tabIme)) {
                        RoomView tab = new RoomView(unuce.getDraftNode(), (Building) dete.getDraftNode(), new Dimension(1, 1), true);
                        tabovi.addTab(tabIme, tab);
                        tabovi.setBackgroundAt(j, buildingColor);

                    }
                }
            } else if (dete.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.ROOM) {
                if (!daLiVecPostojiTab(dete.getDraftNode().getName())) {
                    String tabIme = dete.getDraftNode().getName();
                    RoomView tab = new RoomView(dete.getDraftNode(), null, new Dimension(0, 0), true);
                    if (dete.getDraftNode().getParent().getDraftNodeType() == DraftNode.DraftNodeType.BUILDING) {
                        dete.getDraftNode().getParent();
                        tab = new RoomView(dete.getDraftNode(), (Building) dete.getDraftNode().getParent(), new Dimension(0, 0), true);
                    }
                    tabovi.addTab(tabIme, tab);
                    ObojiTabove();
                }
            }

        }
    }

    public void ObojiTabove() {
        for (int i = 0; i < tabovi.getTabCount(); i++) {

            Component component = tabovi.getComponentAt(i);
            RoomView jp = (RoomView) component;
            if (jp.otac != null)
                tabovi.setBackgroundAt(i, jp.otac.getColor());
            else tabovi.setBackgroundAt(i, Color.white);
        }
    }

    private Boolean daLiVecPostojiTab(String ime) {
        for (int i = 0; i < tabovi.getTabCount(); i++) {
            if (tabovi.getTitleAt(i).equals(ime)) {
                return true;
            }
        }
        return false;
    }
}
