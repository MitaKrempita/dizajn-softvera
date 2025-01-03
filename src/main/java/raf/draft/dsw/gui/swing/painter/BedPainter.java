package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.elements.Bed;

import javax.swing.*;
import java.awt.*;

public class BedPainter extends Painter {
    private Bed bed;
    private JTabbedPane tabovi = MainFrame.getInstance().getTabovi();
    private RoomView selectedTab= (RoomView) tabovi.getSelectedComponent();
    private Room room;
    public BedPainter(Bed bed)
    {

        this.bed = bed;
        room = selectedTab.getRoom();
        if(!room.getFurniture().contains(bed)) {
            room.getFurniture().add(bed);
        }
        if(!room.getChildren().contains(bed))
        {
            room.addChild(bed);
        }
        selectedTab.getElementPainters().add(this);
    }
    @Override
    public void paint(Graphics2D g2D) {
        int x = Math.round(bed.getLocation().x * selectedTab.getRazlikaX());
        int y = Math.round(bed.getLocation().y* selectedTab.getRazlikaY());
        int width = Math.round(bed.getDimension().width/ selectedTab.getRazlikaWid());
        int height = Math.round(bed.getDimension().height/ selectedTab.getRazlikaHei());

        g2D.drawRect(x,y,width,height);
        g2D.drawRect(x+width/4,y+height/8,width/2,height/8);
        if (selectedTab != null) {
            selectedTab.repaint();
        }
    }
}
