package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.elements.Toilet;

import java.awt.*;

public class ToiletPainter extends Painter{

    Toilet toilet;
    private RoomView selectedTab= (RoomView)  MainFrame.getInstance().getTabovi().getSelectedComponent();
    private Room room;
    public ToiletPainter(Toilet toilet)
    {
        this.toilet = toilet;
        room = selectedTab.getRoom();
        if(!room.getFurniture().contains(toilet)) {
            room.getFurniture().add(toilet);
        }
        if(!room.getChildren().contains(toilet))
        {
            room.addChild(toilet);
        }
        selectedTab.getElementPainters().add(this);
    }
    @Override
    public void paint(Graphics2D g2D) {
        int x = Math.round(toilet.getLocation().x * selectedTab.getRazlikaX());
        int y =Math.round(toilet.getLocation().y* selectedTab.getRazlikaY());
        int width = Math.round(toilet.getDimension().width/ selectedTab.getRazlikaWid());
        int height = Math.round(toilet.getDimension().height/ selectedTab.getRazlikaHei());

            g2D.drawRect(x,y,width,height/4);
            g2D.drawArc(x,y,width,height,150,240);

            g2D.drawLine(x+(3*width)/8,y+(3*height)/8,x+(5*width)/8,y+(3*height)/8);
            g2D.drawArc(x+(3*width)/8,y+(2*height)/8,(width)/4,(height)/4,180,180);
        if (selectedTab != null) {
            selectedTab.repaint();
        }
    }
}
