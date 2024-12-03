package raf.draft.dsw.gui.swing.tree;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.painter.*;
import raf.draft.dsw.gui.swing.painter.Painter;
import raf.draft.dsw.model.structures.Building;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;

@Getter
@Setter
public class CustomJPanel extends JPanel {

    public Building otac;
    private Dimension dimension;
    private boolean novajlija;
    private Painter elementPainter;

    public CustomJPanel(Building otac, Dimension dimension,boolean novajlija) {
        this.otac = otac;
        this.dimension = dimension;
        this.novajlija = novajlija;
    }
    public CustomJPanel(Painter elementPainter) {
        this.elementPainter = elementPainter;
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D) g;
        System.out.println("Uso u paincompontent CustomJPnela");
        g2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (elementPainter != null) {
            elementPainter.paint(g2D);
        }

        if (novajlija) Border(g2D);

    }
    public void Border(Graphics2D g2D)
    {

        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int w = dimension.width;
        int h = dimension.height;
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
        System.out.println(w + " "+h);
        float rectWidth = Math.round(panelWidth*actualW);
        float rectHeight = Math.round(panelHeight*actualH);

        float x = (panelWidth - rectWidth) / 2;
        float y = (panelHeight - rectHeight) / 2;


        Shape rootRect = new Rectangle2D.Float(x, y, rectWidth-1, rectHeight-1);
        g2D.setColor(Color.BLACK);
        g2D.draw(rootRect);
        System.out.println(w + " " + h);

    }


}

