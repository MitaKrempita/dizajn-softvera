package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.elements.Sink;

import java.awt.*;

public class SinkPainter extends Painter{
    Sink sink;
    private Room room;
    private RoomView selectedTab= (RoomView)  MainFrame.getInstance().getTabovi().getSelectedComponent();
    public SinkPainter(Sink sink)
    {
        this.sink = sink;
        room = selectedTab.getRoom();
        if(!room.getFurniture().contains(sink)) {
            room.getFurniture().add(sink);
        }
        if(!room.getChildren().contains(sink))
        {
            room.addChild(sink);
        }
        selectedTab.getElementPainters().add(this);
    }
    @Override
    public void paint(Graphics2D g2D) {
        int x = Math.round(sink.getLocation().x * selectedTab.getRazlikaX());
        int y =Math.round(sink.getLocation().y* selectedTab.getRazlikaY());
        int width = Math.round(sink.getDimension().width/ selectedTab.getRazlikaWid());
        int height = Math.round(sink.getDimension().height/ selectedTab.getRazlikaHei());

        g2D.drawLine(x,y,x+width,y);
        g2D.drawLine(x,y,x+width/2,y+height);
        g2D.drawLine(x+width/2,y+height,x+width,y);
        int centerX = (x + (x + width) + (x + width / 2)) / 3;
        int centerY = (y + y + (y + height)) / 3;

        float scaleFactor = Math.min(width, height) * 0.1f;

        Font font = new Font("Arial", Font.PLAIN, (int) scaleFactor);
        g2D.setFont(font);
        FontMetrics fm = g2D.getFontMetrics();
        int stringWidth = fm.stringWidth("●");
        int stringHeight = fm.getAscent();

        int textX = centerX - stringWidth / 2;
        int textY = centerY + stringHeight / 4;
        g2D.drawString("●", textX, textY);
        if (selectedTab != null) {
            selectedTab.repaint();
        }
    }
}
