package raf.draft.dsw.gui.swing.tree;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.RoomListener;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.painter.*;
import raf.draft.dsw.gui.swing.painter.Painter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.util.*;
import java.util.List;

@Getter
@Setter
public class CustomJPanel extends JPanel {
    public Room room;
    public Building otac;
    private Dimension dimension;
    private boolean novajlija;
    private Painter elementPainter;
    private List<Painter> elementPainters = new ArrayList<>();
    private float razlikaWid=0,razlikaHei=0;
    private float razlikaX=1,razlikaY=1;
    int prevHeight =1;
    int prevWidth =1;
    int flag=0;
    private HashMap<Painter,RoomElement> hashMap = new HashMap<>();
    private Rectangle rectangle;
    private float zoomFactor = 1.0f;
    private Rectangle2D rootRect;

    public CustomJPanel(DraftNode odabran, Building otac, Dimension dimension, boolean novajlija) {
        this.otac = otac;
        this.dimension = dimension;
        this.novajlija = novajlija;
        this.room =(Room)odabran;
        this.rectangle= new Rectangle();
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                repaint();
                handleMouseClicked(e);
            }
        });


        addMouseWheelListener(this::handleZoom);

        Timer zoomStopTimer = new Timer(500, e -> stopZooming());
        zoomStopTimer.setRepeats(false);
        this.addMouseListener(new RoomListener());

    }

    public CustomJPanel(Painter elementPainter) {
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
        if (elementPainter != null) {
         if(!elementPainters.contains(elementPainter))
         {
             elementPainters.add(elementPainter);
             if(!hashMap.containsKey(elementPainter))
             {
                hashMap.put(elementPainter,room.furniture.getLast());
             }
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
    public void Border(Graphics2D g2D)
    {
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int w = dimension.width;
        int h = dimension.height;
        if(getHeight()!=0 && getWidth()!=0 && flag==0)
        {
            flag++;
            prevHeight=getHeight();
            prevWidth=getWidth();
        }
        float actualW = 0, actualH = 0;
        int flag=0;
        if (w == h) {
            actualW = 1;
            actualH = 1;
        } else if (w < h) {
            actualW = (float)w / (float)h;
            flag=1;
        }
        else{
            actualH = (float)h / (float)w;
            flag = 2;
        }
        if (flag == 2)
            actualW = 1;
        else if (flag == 1){
            actualH = 1;
        }
        float rectWidth = Math.round(panelWidth*actualW);
        float rectHeight = Math.round(panelHeight*actualH);

        float x = (panelWidth - rectWidth) / 2;
        float y = (panelHeight - rectHeight) / 2;


        rootRect = new Rectangle2D.Float(x, y, rectWidth-1, rectHeight-1);
        g2D.setColor(Color.BLACK);
        g2D.draw(rootRect);
        razlikaHei=h/rectHeight;
        razlikaWid = w/rectWidth;
            razlikaX= (float) getWidth() /prevWidth;
            razlikaY= (float) getHeight() /prevHeight;
            rectangle.setBounds((int) x,(int)y,(int)rectWidth-1,(int)rectHeight-1);

    }
    public void updatePanelWithNewRoom(DraftNode newRoom, Building parentBuilding) {
        this.room = (Room) newRoom;
        this.otac = parentBuilding;
        repaint();
    }
    //TODO: zoom u painter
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
private void handleMouseClicked(MouseEvent e) {
    if (isNovajlija()) {
        System.out.println("uso odje");
        int width = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite širinu"));
        int height = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite visinu"));
        setDimension(new Dimension(width, height));
        ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().notifySubscribers("Provera popunjenosti" + this);
        repaint();
    }
    setNovajlija(false);
}
private void  stopZooming()
    {}
    private void adjustRoomElements() {
        for (RoomElement roomElement : room.getFurniture()) {
           roomElement.setRectangle(new Rectangle((int)(roomElement.getLocation().x*zoomFactor*getRazlikaX()), (int) (roomElement.getLocation().y*zoomFactor*getRazlikaY())
                   , (int) ((roomElement.getDimension().width*zoomFactor)/getRazlikaWid()), (int) ((roomElement.getDimension().height*zoomFactor)/getRazlikaHei())));
            System.out.println(roomElement.getRectangle() + " " + roomElement);
        }
    }


}

