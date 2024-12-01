package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.model.structures.elements.Table;

import java.awt.*;
import java.awt.geom.GeneralPath;

public class TablePainter {
    public void paint(Graphics2D g2d, Table table) {
        g2d.drawRect(table.getLocation().x,table.getLocation().y,table.getDimension().width,table.getDimension().height);
    }
}
