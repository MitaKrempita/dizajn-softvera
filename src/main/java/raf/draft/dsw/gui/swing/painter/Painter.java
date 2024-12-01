package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.RoomElement;
import raf.draft.dsw.model.structures.elements.Toilet;

import javax.swing.*;
import java.awt.*;

public abstract class Painter extends JPanel{
    private RoomElement model;
    private CustomJPanel panel;

    public Painter(RoomElement model) {
        this.model = model;
    }
    public Painter(CustomJPanel panel)
    {
        this.panel = panel;
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        applyTransformations(g2d);

    }

    private void applyTransformations(Graphics2D g2d) {
        g2d.rotate(Math.toRadians(model.getRotation()), model.getLocation().x + model.getDimension().width / 2,
                model.getLocation().y + model.getDimension().height / 2);
    }
}
