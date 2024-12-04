package raf.draft.dsw.gui.swing.tree;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.painter.*;
import raf.draft.dsw.gui.swing.painter.Painter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.*;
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
    private HashMap<RoomElement,Painter> hashMap = new HashMap<>();

    public CustomJPanel(DraftNode odabran, Building otac, Dimension dimension, boolean novajlija) {
        this.otac = otac;
        this.dimension = dimension;
        this.novajlija = novajlija;
        this.room =(Room)odabran;
    }
    public CustomJPanel(Painter elementPainter) {
        this.elementPainter = elementPainter;
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D) g;
        g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (elementPainter != null) {
         if(!elementPainters.contains(elementPainter))
         {
             elementPainters.add(elementPainter);
         }
        }
        for (Painter painter : elementPainters) {
            painter.paint(g2D);
        }
        for (int i = 0; i < room.furniture.size(); i++) {
            if(!hashMap.containsKey(room.getFurniture().get(i)))
            {
                hashMap.put(room.furniture.get(i),elementPainter);
            }
        }
            Border(g2D);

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


        Shape rootRect = new Rectangle2D.Float(x, y, rectWidth-1, rectHeight-1);
        g2D.setColor(Color.BLACK);
        g2D.draw(rootRect);
        razlikaHei=h/rectHeight;
        razlikaWid = w/rectWidth;
            razlikaX= (float) getWidth() /prevWidth;
            razlikaY= (float) getHeight() /prevHeight;

    }

}

