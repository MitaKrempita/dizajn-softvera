package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.elements.Closet;

import javax.swing.*;
import java.awt.*;

public class ClosetPainter extends Painter{
    Closet closet;
    private JTabbedPane tabovi = MainFrame.getInstance().getTabovi();
    private RoomView selectedTab= (RoomView) tabovi.getSelectedComponent();
    private Room room;
    public ClosetPainter(Closet closet)
    {
        this.closet =  closet;
        room = selectedTab.getRoom();
        if(!room.getFurniture().contains(closet)) {
            room.getFurniture().add(closet);
        }
        if(!room.getChildren().contains(closet))
        {
            room.addChild(closet);
        }
        selectedTab.getElementPainters().add(this);
    }
    @Override
    public void paint(Graphics2D g2D) {

        int x = Math.round(closet.getLocation().x * selectedTab.getRazlikaX());
        int y =Math.round(closet.getLocation().y* selectedTab.getRazlikaY());
        int width = Math.round(closet.getDimension().width/ selectedTab.getRazlikaWid());
        int height = Math.round(closet.getDimension().height/ selectedTab.getRazlikaHei());

        g2D.drawRect(x,y,width,height);
        int fontSize = (int) (Math.min(width, height) * 0.1f);
        g2D.setFont(new Font("Arial", Font.PLAIN, fontSize));

        g2D.drawString("X", x + width / 2 - fontSize / 2, y + height / 2 + fontSize / 4);
        if (selectedTab != null) {
            selectedTab.repaint();
        }
    }
}
