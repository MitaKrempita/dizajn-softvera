package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.elements.Table;

import java.awt.*;

public class TablePainter extends Painter {
    private Table table;
    private RoomView selectedTab= (RoomView)  MainFrame.getInstance().getTabovi().getSelectedComponent();
    private Room room;
    public TablePainter(Table table)
    {
        this.table = table;
        room = selectedTab.getRoom();
        if(!room.getFurniture().contains(table)) {
            room.getFurniture().add(table);
        }
        if(!room.getChildren().contains(table))
        {
            room.addChild(table);
        }
        selectedTab.getElementPainters().add(this);
    }

    @Override
    public void paint(Graphics2D g2D) {
        int x = Math.round(table.getLocation().x * selectedTab.getRazlikaX());
        int y =Math.round(table.getLocation().y* selectedTab.getRazlikaY());
        int width = Math.round(table.getDimension().width/ selectedTab.getRazlikaWid());
        int height = Math.round(table.getDimension().height/ selectedTab.getRazlikaHei());

        g2D.drawRect(x, y, width, height);
        int dotSize = 10;

        g2D.fillOval(x - dotSize / 2, y - dotSize / 2, dotSize, dotSize);
        g2D.fillOval(x + width - dotSize / 2, y - dotSize / 2, dotSize, dotSize);
        g2D.fillOval(x - dotSize / 2, y + height - dotSize / 2, dotSize, dotSize);
        g2D.fillOval(x + width - dotSize / 2, y + height - dotSize / 2, dotSize, dotSize);
        if (selectedTab != null) {
            selectedTab.repaint();
        }
    }
}
