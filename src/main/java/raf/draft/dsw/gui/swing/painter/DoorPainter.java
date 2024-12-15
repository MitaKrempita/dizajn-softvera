package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.elements.Door;

import javax.swing.Painter;
import javax.swing.*;
import java.awt.*;

public class DoorPainter extends Painter {

    Door door;
    private JTabbedPane tabovi = MainFrame.getInstance().getTabovi();
    private RoomView selectedTab= (RoomView) tabovi.getSelectedComponent();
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
        g2D.drawArc(x-width,y,width*2,height*2,0,90);
        g2D.drawLine(x,y,x,y+height);
        if (selectedTab != null) {
            selectedTab.repaint();
        }

    }
}
