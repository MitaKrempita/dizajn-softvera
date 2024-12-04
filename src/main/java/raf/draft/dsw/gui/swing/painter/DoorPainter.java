package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.elements.Door;

import javax.swing.*;
import java.awt.*;

public class DoorPainter extends Painter{

    Door door;
    private JTabbedPane tabovi = MainFrame.getInstance().getTabovi();
    private CustomJPanel selectedTab= (CustomJPanel) tabovi.getSelectedComponent();
    public DoorPainter(Door door)
    {
        this.door = door;
        selectedTab.setElementPainter(this);
    }
    @Override
    public void paint(Graphics2D g2D) {
        int x = Math.round(door.getLocation().x * selectedTab.getRazlikaX());
        int y =Math.round(door.getLocation().y* selectedTab.getRazlikaY());
        int width = Math.round(door.getDimension().width/ selectedTab.getRazlikaWid());
        int height = Math.round(door.getDimension().height/ selectedTab.getRazlikaHei());
        g2D.drawArc(x,y,width,height,0,90);
        g2D.drawLine(x+width/2,y,x+width/2,y+height/2);

    }
}
